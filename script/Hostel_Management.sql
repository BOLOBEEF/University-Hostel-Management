
DROP TABLE IF EXISTS departments CASCADE;
CREATE TABLE departments(
    department_id INT PRIMARY KEY,
    department_name VARCHAR(20)
);
 
DROP TABLE IF EXISTS students CASCADE;
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    ssn VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(20) NOT NULL,
    middle_name VARCHAR(20) NOT NULL,
    last_name VARCHAR(20) NOT NULL,
    year_of_study INT NOT NULL,
    phone_number VARCHAR(11),
    email VARCHAR(30) UNIQUE,
    department_id INT REFERENCES departments(department_id)
        ON DELETE CASCADE
);
 
DROP TABLE IF EXISTS phones CASCADE;
CREATE TABLE phones(
    student_id INT REFERENCES students(student_id)
        ON DELETE CASCADE,
    phone_number VARCHAR(13),
 
    CONSTRAINT PK_Student_Phones
        PRIMARY KEY (student_id, phone_number)
);
 
DROP TABLE IF EXISTS blocks CASCADE;
CREATE TABLE blocks (
    block_id SERIAL PRIMARY KEY,
    block_name VARCHAR(50) NOT NULL,
    total_floors INT CHECK (total_floors > 1)
);
 
DROP TABLE IF EXISTS rooms CASCADE;
CREATE TABLE rooms (
    block_id INT NOT NULL
        REFERENCES blocks(block_id)
        ON DELETE CASCADE,
    room_number INT NOT NULL,
    room_type VARCHAR(10) NOT NULL,
    status VARCHAR(15),
 
    CONSTRAINT PK_Rooms
        PRIMARY KEY (block_id, room_number)
);
 
CREATE OR REPLACE VIEW blocks_with_room_count AS
SELECT b.*, COUNT(r.room_number) AS number_of_rooms
FROM blocks b
LEFT JOIN rooms r ON r.block_id = b.block_id
GROUP BY b.block_id;
 
DROP TABLE IF EXISTS wardens CASCADE;
CREATE TABLE wardens(
    warden_id INT PRIMARY KEY,
    ssn VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(20) NOT NULL,
    middle_name VARCHAR(20) NOT NULL,
    last_name VARCHAR(20) NOT NULL,
    block_id INT REFERENCES blocks(block_id)
        ON DELETE SET NULL
);
 
DROP TABLE IF EXISTS occupations CASCADE;
CREATE TABLE occupations (
    student_id INT NOT NULL,
    block_id INT NOT NULL,
    room_number INT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NULL,
 
    CONSTRAINT PK_Occupations
        PRIMARY KEY (student_id, block_id, room_number, check_in_date),
 
    CONSTRAINT FK_Occupations_Students
        FOREIGN KEY (student_id) REFERENCES students(student_id)
        ON DELETE CASCADE,
 
    CONSTRAINT FK_Occupations_Rooms
        FOREIGN KEY (block_id, room_number) REFERENCES rooms(block_id, room_number)
        ON DELETE CASCADE,
 
    CONSTRAINT CK_Occupations_Dates
        CHECK (check_out_date IS NULL OR check_out_date > check_in_date)
);
 
DROP TABLE IF EXISTS payments CASCADE;
CREATE TABLE payments(
    payment_id SERIAL PRIMARY KEY,
    amount_due DECIMAL(12, 2) NOT NULL,
    amount_paid DECIMAL(12, 2) NOT NULL,
    payment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
 
    student_id INT REFERENCES students(student_id)
        ON DELETE CASCADE
);

--REQUIRED VIEW

CREATE OR REPLACE VIEW housing_details AS
SELECT 
	s.student_id,
	s.first_name AS student_name,
	s.phone_number,
	d.department_name,
	b.block_name,
	r.room_number,
	r.room_type,
	o.check_in_date,
	w.first_name AS warden_name
FROM students s
JOIN departments d ON s.department_id=d.department_id
JOIN occupations o ON o.student_id=s.student_id
JOIN rooms r ON o.block_id=r.block_id AND o.room_number=r.room_number
JOIN blockS b ON r.block_id=b.block_id
JOIN wardens w ON w.block_id=b.block_id
WHERE o.check_out_date IS NULL;

--required materialized view
CREATE MATERIALIZED VIEW payment_report AS
SELECT 
	s.student_id AS id,
	s.first_name AS student_name,
	sum(p.amount_due) AS total_due,
	sum(p.amount_paid) AS total_paid
FROM students s
JOIN payments p ON p.student_id=s.student_id
GROUP BY s.student_id,s.first_name
WITH NO DATA;


--testing
-- REFRESH MATERIALIZED VIEW payment_report;
-- SElECT * FROM payment_report;

CREATE OR REPLACE FUNCTION stud_balance(s_id IN INT)
RETURNS NUMERIC 
LANGUAGE plpgsql
AS $$
DECLARE 
	ans NUMERIC;
BEGIN
	SELECT COALESCE(SUM(amount_due)-SUM(amount_paid),0) INTO ans
	FROM payments
	where student_id=s_id;
	return ans;
END;
$$;

-- test
-- SELECT student_id, first_name,stud_balance(student_id) AS balance
-- FROM students;

--required procedure
CREATE OR REPLACE PROCEDURE update_room(block IN INT,room_num IN INT,new_stat IN VARCHAR(15))
LANGUAGE plpgsql
AS $$
BEGIN
	UPDATE rooms 
	SET status=new_stat
	where block_id=block AND room_number=room_num;
END;
$$;

-- test
--call update_room(1,101,'Avialable');

--required index
CREATE INDEX idx_payments ON payments(student_id);


--fast_test
-- SELECT * FROM blocks_with_room_count;
-- SELECT * FROM housing_details;
-- SELECT * FROM payment_report;
-- SELECT student_id, first_name, stud_balance(student_id) AS balance FROM students;
-- CALL update_room(1, 101, 'Available');

-- -- Adding Data
-- INSERT INTO departments (department_id, department_name) VALUES
-- (1, 'Computer Science'),
-- (2, 'Engineering'),
-- (3, 'Medicine');
 
-- INSERT INTO students (student_id, ssn, first_name, middle_name, last_name, year_of_study, phone_number, email, department_id) VALUES
-- (1, '30501011234567', 'Ahmed',   'Mohamed', 'Hassan', 1, '01012345678', 'ahmed.hassan@mail.com',   1),
-- (2, '30402021234568', 'Omar',    'Khaled',  'Ali',    2, '01123456789', 'omar.ali@mail.com',        2),
-- (3, '30303031234569', 'Youssef', 'Ibrahim', 'Samir',  3, '01234567890', 'youssef.samir@mail.com',   3);
 
-- INSERT INTO phones (student_id, phone_number) VALUES
-- (1, '01012345678'),
-- (2, '01123456789'),
-- (3, '01234567890');
 
-- INSERT INTO blocks (block_name, total_floors) VALUES
-- ('Block A', 4),
-- ('Block B', 3),
-- ('Block C', 5);
 
-- INSERT INTO rooms (block_id, room_number, room_type, status) VALUES
-- (1, 101, 'Single', 'Occupied'),
-- (1, 102, 'Double', 'Available'),
-- (1, 103, 'Triple', 'Maintenance'),
-- (2, 201, 'Double', 'Occupied'),
-- (2, 202, 'Single', 'Available'),
-- (2, 203, 'Triple', 'Reserved'),
-- (3, 301, 'Triple', 'Occupied'),
-- (3, 302, 'Double', 'Available'),
-- (3, 303, 'Single', 'Closed');
 
-- INSERT INTO wardens (warden_id, ssn, first_name, middle_name, last_name, block_id) VALUES
-- (1, '27001011234501', 'Mahmoud', 'Adel',  'Fathy', 1),
-- (2, '27502021234502', 'Hany',    'Samir', 'Nabil', 2),
-- (3, '28003031234503', 'Tarek',   'Sayed', 'Zaki',  3);
 
-- INSERT INTO occupations (student_id, block_id, room_number, check_in_date, check_out_date) VALUES
-- (1, 1, 101, '2026-09-01', NULL),
-- (2, 2, 201, '2026-09-05', NULL),
-- (3, 3, 301, '2026-02-01', '2026-06-30');
 
-- INSERT INTO payments (amount_due, amount_paid, payment_date, status, student_id) VALUES
-- (500.00, 500.00, '2026-09-02', 'Paid',    1),
-- (500.00, 250.00, '2026-09-06', 'Partial', 2),
-- (450.00,   0.00, '2026-09-10', 'Unpaid',  3);