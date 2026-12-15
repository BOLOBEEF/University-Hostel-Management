USE master;
DROP DATABASE HostelManagement;
GO
CREATE DATABASE HostelManagement;
GO
USE HostelManagement;
GO

DROP TABLE IF EXISTS departments;
CREATE TABLE departments(
    department_id INT PRIMARY KEY,
    department_name VARCHAR(20),
);
GO

DROP TABLE IF EXISTS students;
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    ssn VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(20) NOT NULL,
    middle_name VARCHAR(20) NOT NULL,
    last_name VARCHAR(20) NOT NULL,
    year_of_study INT NOT NULL,
    phone_number VARCHAR(11),   -- can't be a number bec it starts with 0
    email VARCHAR(30),
    department_id INT REFERENCES departments(department_id)
        ON DELETE CASCADE
);
GO

DROP TABLE IF EXISTS phones;
CREATE TABLE phones(
    student_id INT REFERENCES students(student_id)
        ON DELETE CASCADE,
    phone_number VARCHAR(13),   -- can't be a number bec it starts with 0

    CONSTRAINT PK_Student_Phones
        PRIMARY KEY (student_id, phone_number)
);
GO

DROP TABLE IF EXISTS blocks;
CREATE TABLE blocks (
    block_id INT IDENTITY PRIMARY KEY,
    block_name VARCHAR(50) NOT NULL,
    total_floors INT CHECK (total_floors > 1)
);
GO

DROP TABLE IF EXISTS rooms;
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
GO

DROP TABLE IF EXISTS wardens;
CREATE TABLE wardens(
    warden_id INT PRIMARY KEY,
    ssn VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(20) NOT NULL,
    middle_name VARCHAR(20) NOT NULL,
    last_name VARCHAR(20) NOT NULL,
    block_id INT REFERENCES blocks(block_id)
        ON DELETE SET NULL
);
GO


DROP TABLE IF EXISTS occupations;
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
GO

DROP TABLE IF EXISTS payments;
CREATE TABLE payments(
    payment_id INT PRIMARY KEY IDENTITY,
    amount_due DECIMAL(5, 2) NOT NULL,
    amount_paid DECIMAL(5, 2) NOT NULL,
    payment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    student_id INT REFERENCES students(student_id)
        ON DELETE CASCADE
);
GO

DROP FUNCTION IF EXISTS fn_CountRooms;
GO

CREATE FUNCTION fn_CountRooms (@block_id INT)
RETURNS INT
AS
BEGIN
    RETURN (SELECT COUNT(*) FROM rooms WHERE block_id = @block_id);
END;
GO

ALTER TABLE blocks
ADD number_of_rooms AS dbo.fn_CountRooms(block_id);
GO

SELECT * FROM students;
SELECT * FROM departments;
SELECT * FROM occupations;
SELECT * FROM payments;
SELECT * FROM phones;
SELECT * FROM wardens;
SELECT * FROM rooms;
SELECT * FROM blocks;
GO

INSERT INTO departments (department_id, department_name) VALUES
(1, 'Computer Science'),
(2, 'Engineering'),
(3, 'Medicine');
GO

INSERT INTO students (student_id, ssn, first_name, middle_name, last_name, year_of_study, phone_number, email, department_id) VALUES
(1, '30501011234567', 'Ahmed',  'Mohamed', 'Hassan', 1, '01012345678', 'ahmed.hassan@mail.com', 1),
(2, '30402021234568', 'Omar',   'Khaled',  'Ali',    2, '01123456789', 'omar.ali@mail.com',       2),
(3, '30303031234569', 'Youssef','Ibrahim', 'Samir',  3, '01234567890', 'youssef.samir@mail.com',  3);
GO

INSERT INTO phones (student_id, phone_number) VALUES
(1, '01012345678'),
(2, '01123456789'),
(3, '01234567890');
GO

INSERT INTO blocks (block_name, total_floors) VALUES
('Block A', 4),
('Block B', 3),
('Block C', 5);
GO

INSERT INTO rooms (block_id, room_number, room_type, status) VALUES
-- Block 1
(1, 101, 'Single', 'Occupied'),
(1, 102, 'Double', 'Available'),
(1, 103, 'Triple', 'Maintenance'),
-- Block 2
(2, 201, 'Double', 'Occupied'),
(2, 202, 'Single', 'Available'),
(2, 203, 'Triple', 'Reserved'),
-- Block 3
(3, 301, 'Triple', 'Occupied'),
(3, 302, 'Double', 'Available'),
(3, 303, 'Single', 'Closed');
GO

INSERT INTO wardens (warden_id, ssn, first_name, middle_name, last_name, block_id) VALUES
(1, '27001011234501', 'Mahmoud', 'Adel',  'Fathy', 1),
(2, '27502021234502', 'Hany',    'Samir', 'Nabil', 2),
(3, '28003031234503', 'Tarek',   'Sayed', 'Zaki',  3);
GO

INSERT INTO occupations (student_id, block_id, room_number, check_in_date, check_out_date) VALUES
(1, 1, 101, '2026-09-01', NULL),
(2, 2, 201, '2026-09-05', NULL),
(3, 3, 301, '2026-02-01', '2026-06-30');
GO

INSERT INTO payments (amount_due, amount_paid, payment_date, status, student_id) VALUES
(500.00, 500.00, '2026-09-02', 'Paid',    1),
(500.00, 250.00, '2026-09-06', 'Partial', 2),
(450.00,   0.00, '2026-09-10', 'Unpaid',  3);
GO

-- Check
-- SELECT * FROM students;
-- SELECT * FROM departments;
-- SELECT * FROM occupations;
-- SELECT * FROM payments;
-- SELECT * FROM phones;
-- SELECT * FROM wardens;
-- SELECT * FROM rooms;
-- SELECT * FROM blocks;