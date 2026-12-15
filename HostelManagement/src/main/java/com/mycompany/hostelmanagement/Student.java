/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmanagement;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author El_Sha3r
 */

@Entity
@Table(name = "students")   
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long student_id;
    
    @Column(name = "SSN", nullable = false, unique = true)
    private String ssn;
    
    @Column(name = "First_name", nullable = false, length = 100)
    private String first_name;
    
    @Column(name = "Middle_name", nullable = false, length = 100)
    private String middle_name;
    
    @Column(name = "Last_name", nullable = false, length = 100)
    private String last_name;
    
    @Column(name = "Year_of_study", nullable = false)
    private int year_of_study;
    
    @Column(name = "Email", nullable = true, unique = true, length = 100)
    private String email;
    
    @ManyToOne
    @JoinColumn(name="Department_id") 
    private Department department;
    
    @Column(name = "Phone_number",length=13)
    private String phone_number;
    @ElementCollection
    @CollectionTable(
        name = "phones",
        joinColumns = @JoinColumn(name = "student_id")
    )
    @Column(name = "Phone_number")
    private List<String> phone_numbers = new ArrayList<>();
    
    public Student() {}

    public Student (String ssn, String first_name, String middle_name, String last_name, int year_of_study, String email, Department dept)
    {
        this.ssn = ssn;
        this.first_name = first_name;
        this.middle_name = middle_name;
        this.last_name = last_name;
        this.year_of_study = year_of_study;
        this.email = email;
        this.department = dept;
    }
    
    public static void insertStudent(EntityManagerFactory emf, String SSN, String first_name, String middle_name, String last_name, int year_of_study, String email, long department_id, String phone)
    {
        EntityManager em = emf.createEntityManager();
        try{
            em.getTransaction().begin();
            
            Department dept = em.find(Department.class, department_id);
            if(dept == null)
            {
                throw new Exception("The Department with ID: " + department_id + ", isn't FOUND!");
            }
            
            
            Student std = new Student();
            std.set_Student_SSN(SSN);
            std.set_student_FirstName(first_name);
            std.set_student_MiddleName(middle_name);
            std.set_student_LastName(last_name);
            std.set_yearOfStudy(year_of_study);
            std.set_email(email);
            std.set_department(dept);
            std.add_phone_number(phone);
            
            em.persist(std);
            em.getTransaction().commit();
            System.out.println("Student: " + first_name + " " + middle_name + " " + last_name + " is inserted Successfully");
        }
        catch (Exception e){
            if(em.getTransaction().isActive())
            {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
        finally{
            em.close();
        }
    }
    
    
    public long get_student_Id(){return student_id;}
    
    public void set_Student_SSN(String ssn){this.ssn = ssn;}
    public String get_Student_SSN(){return ssn;}
    
    public void set_student_FirstName(String name){this.first_name = name;}
    public String get_student_FirstName(){return first_name;}

    public void set_student_MiddleName(String name){this.middle_name = name;}
    public String get_student_MiddleName(){return middle_name;}
    
    public void set_student_LastName(String name){this.last_name = name;}
    public String get_student_LastName(){return last_name;}
    
    public void set_yearOfStudy(int year){this.year_of_study = year;}
    public int get_yearOfStudy(){return year_of_study;}
    
    public void set_email(String email){this.email = email;}
    public String get_email(){return email;}
    
    public void set_department(Department dept){this.department = dept;}
    public Department get_department(){return department;}
    
    
    public List<String> get_phone_numbers() {
        return phone_numbers;
    }

    public void add_phone_number(String phone) {
        phone_numbers.add(phone);
    }

    public void remove_phone_number(String phone) {
        phone_numbers.remove(phone);
    }
}
