package com.mycompany.hostelmanagement;

import jakarta.persistence.*;

/**
 *
 * @author Osama
 */
@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private long Department_id;

    @Column(name = "department_name", nullable = false, length = 100)
    private String Department_name;

    public Department() {
    }

    public Department(String Department_name) {
        this.Department_name = Department_name;
    }

    public static void insertDepartment(EntityManagerFactory emf, String departmentName) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Department dept = new Department(departmentName);
            em.persist(dept);
            em.getTransaction().commit();
            System.out.println("Department inserted successfully: " + departmentName);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void set_Department_id(long Department_id) {
        this.Department_id = Department_id;
    }

    public long get_Department_id() {
        return Department_id;
    }

    public void set_Department_name(String Department_name) {
        this.Department_name = Department_name;
    }

    public String get_Department_name() {
        return Department_name;
    }
}