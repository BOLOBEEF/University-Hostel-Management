/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmanagement;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author Omar Ahmed
 */
@Entity
@Table(name = "occupations")
@IdClass(Occupation.OccupationKey.class)
public class Occupation {

    @Id
    @Column(name = "student_id", nullable = false)
    private long student_id;

    @Id
    @Column(name = "block_id", nullable = false)
    private int block_id;

    @Id
    @Column(name = "room_number", nullable = false)
    private int room_number;

    @Id
    @Column(name = "check_in_date", nullable = false)
    private LocalDate check_in_date;

    @Column(name = "check_out_date", nullable = true)
    private LocalDate check_out_date;

    @ManyToOne
    @JoinColumn(name = "student_id", insertable = false, updatable = false, nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "block_id", referencedColumnName = "block_id", insertable = false, updatable = false, nullable = false),
        @JoinColumn(name = "room_number", referencedColumnName = "room_number", insertable = false, updatable = false, nullable = false)
    })
    private Room room;

    public Occupation() {
    }

    public Occupation(long student_id, int block_id, int room_number, LocalDate check_in_date,
                      LocalDate check_out_date, Student student, Room room) {
        this.student_id = student_id;
        this.block_id = block_id;
        this.room_number = room_number;
        this.check_in_date = check_in_date;
        this.check_out_date = check_out_date;
        this.student = student;
        this.room = room;
    }

    public static void insertOccupation(EntityManagerFactory emf, long studentId, int blockId,
                                        int roomNumber, LocalDate checkInDate, LocalDate checkOutDate) {
        EntityManager em = emf.createEntityManager();
        try {
            if (checkOutDate != null && !checkOutDate.isAfter(checkInDate)) {
                throw new IllegalArgumentException("check_out_date must be after check_in_date!");
            }

            em.getTransaction().begin();

            Student student = em.find(Student.class, studentId);
            if (student == null) {
                throw new Exception("Student with id " + studentId + " not found!");
            }

            // لو Room ليها مفتاح مركب غيّر السطر ده حسب مفتاح Room
            Room room = em.find(Room.class, roomNumber);
            if (room == null) {
                throw new Exception("Room with block_id " + blockId + " and room_number " + roomNumber + " not found!");
            }

            Occupation occupation = new Occupation();
            occupation.setStudent_id(studentId);
            occupation.setBlock_id(blockId);
            occupation.setRoom_number(roomNumber);
            occupation.setCheck_in_date(checkInDate);
            occupation.setCheck_out_date(checkOutDate);
            occupation.setStudent(student);
            occupation.setRoom(room);

            em.persist(occupation);
            em.getTransaction().commit();
            System.out.println("Occupation inserted successfully!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public long getStudent_id() {
        return student_id;
    }

    public void setStudent_id(long student_id) {
        this.student_id = student_id;
    }

    public int getBlock_id() {
        return block_id;
    }

    public void setBlock_id(int block_id) {
        this.block_id = block_id;
    }

    public int getRoom_number() {
        return room_number;
    }

    public void setRoom_number(int room_number) {
        this.room_number = room_number;
    }

    public LocalDate getCheck_in_date() {
        return check_in_date;
    }

    public void setCheck_in_date(LocalDate check_in_date) {
        this.check_in_date = check_in_date;
    }

    public LocalDate getCheck_out_date() {
        return check_out_date;
    }

    public void setCheck_out_date(LocalDate check_out_date) {
        this.check_out_date = check_out_date;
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

    public static class OccupationKey implements Serializable {
        private long student_id;
        private int block_id;
        private int room_number;
        private LocalDate check_in_date;

        public OccupationKey() {
        }

        public OccupationKey(long student_id, int block_id, int room_number, LocalDate check_in_date) {
            this.student_id = student_id;
            this.block_id = block_id;
            this.room_number = room_number;
            this.check_in_date = check_in_date;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof OccupationKey that)) return false;
            return student_id == that.student_id
                    && block_id == that.block_id
                    && room_number == that.room_number
                    && Objects.equals(check_in_date, that.check_in_date);
        }

        @Override
        public int hashCode() {
            return Objects.hash(student_id, block_id, room_number, check_in_date);
        }
    }
}