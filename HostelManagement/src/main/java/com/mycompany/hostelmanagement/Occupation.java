package com.mycompany.hostelmanagement;

import jakarta.persistence.*;

/**
 *
 * @author Omar Ayman
 */
@Entity
@Table(name = "occupations", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "room_number", "check_in_date"})
})
public class Occupation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "occupation_id")
    private long occupation_id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "room_number", nullable = false)
    private Room room;

    @Column(name = "check_in_date", nullable = false, length = 20)
    private String check_in_date;

    @Column(name = "check_out_date", nullable = true, length = 20)
    private String check_out_date;

    public Occupation() {
    }

    public Occupation(Student student, Room room, String check_in_date, String check_out_date) {
        this.student = student;
        this.room = room;
        this.check_in_date = check_in_date;
        this.check_out_date = check_out_date;
    }

    public static void insertOccupation(EntityManagerFactory emf, long studentId, int roomNumber,
                                        String checkInDate, String checkOutDate) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Student student = em.find(Student.class, studentId);
            if (student == null) {
                throw new Exception("Student with id " + studentId + " not found!");
            }

            Room room = em.find(Room.class, roomNumber);
            if (room == null) {
                throw new Exception("Room with number " + roomNumber + " not found!");
            }

            Occupation occupation = new Occupation();
            occupation.setStudent(student);
            occupation.setRoom(room);
            occupation.setCheck_in_date(checkInDate);
            occupation.setCheck_out_date(checkOutDate);

            em.persist(occupation);
            em.getTransaction().commit();
            System.out.println("Occupation inserted successfully with ID: " + occupation.getOccupation_id());
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public long getOccupation_id() {
        return occupation_id;
    }

    public void setOccupation_id(long occupation_id) {
        this.occupation_id = occupation_id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String getCheck_in_date() {
        return check_in_date;
    }

    public void setCheck_in_date(String check_in_date) {
        this.check_in_date = check_in_date;
    }

    public String getCheck_out_date() {
        return check_out_date;
    }

    public void setCheck_out_date(String check_out_date) {
        this.check_out_date = check_out_date;
    }
}