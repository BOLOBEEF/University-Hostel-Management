/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmanagement;

import jakarta.persistence.*;
import java.time.*;

/**
 *
 * @author Omar Ahmed
 */
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long payment_id;

    @Column(name = "amount_due", nullable = false)
    private double amount_due;

    @Column(name = "amount_paid", nullable = false)
    private double amount_paid;

    @Column(name = "payment_date", nullable = false)
    private LocalDate payment_date;

    @Column(name = "status", nullable = false)
    private String status;

    @ManyToOne
    @JoinColumn(name = "student_id",nullable=false)
    private Student student;

    public Payment() {
    }

    public Payment(long payment_id, double amount_due, double amount_paid, LocalDate payment_date, String status, Student student) {
        this.payment_id = payment_id;
        this.amount_due = amount_due;
        this.amount_paid = amount_paid;
        this.payment_date = payment_date;
        this.status = status;
        this.student = student;
    }

    public static void insertPayment(EntityManagerFactory emf, double amountDue, double amountPaid,
                                     LocalDate paymentDate, String status, long studentId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Student student = em.find(Student.class, studentId);
            if (student == null) {
                throw new Exception("Student with id " + studentId + " not found!");
            }

            Payment payment = new Payment();
            payment.setAmount_due(amountDue);
            payment.setAmount_paid(amountPaid);
            payment.setPayment_date(paymentDate);
            payment.setStatus(status);
            payment.setStudent(student);

            em.persist(payment);
            em.getTransaction().commit();
            System.out.println("Payment inserted successfully with ID: " + payment.getPayment_id());
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public long getPayment_id() {
        return payment_id;
    }

    public void setPayment_id(long payment_id) {
        this.payment_id = payment_id;
    }

    public double getAmount_due() {
        return amount_due;
    }

    public void setAmount_due(double amount_due) {
        this.amount_due = amount_due;
    }

    public double getAmount_paid() {
        return amount_paid;
    }

    public void setAmount_paid(double amount_paid) {
        this.amount_paid = amount_paid;
    }

    public LocalDate getPayment_date() {
        return payment_date;
    }

    public void setPayment_date(LocalDate payment_date) {
        this.payment_date = payment_date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}