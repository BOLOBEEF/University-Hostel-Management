/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hostelmanagement;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
/**
 *
 * @author project_team
 */

public class HostelManagement {
    public static void main(String[] args) {
        System.out.println("Creating tables in the database");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hostelmanagement");
        Department.insertDepartment(emf, "Computer Science");
        Department.insertDepartment(emf, "Engineering");
        Block.insertBlock(emf, "Block A", 4);
        Block.insertBlock(emf, "Block B", 3);
        Warden.insertWarden(emf, 1, "29901011234567", "Ahmed", "Mohamed", "Ali", 1);
        Warden.insertWarden(emf, 2, "25441011234567", "Gamal", "Ahmed", "Alaa", 2);
        Room.insertRoom(emf, 101, "Single", "Occupied", 1);
        Room.insertRoom(emf, 201, "Double", "Occupied", 2);
        Student.insertStudent(emf, "10", "SpongeBob", "Square", "Pants", 2008, "spongeBob@gmail.com", 1L, "22334455");
        Student.insertStudent(emf, "11", "Ali", "Mohammed", "El_Sha3r", 2025, "Tanjiro@gmail.com", 2L, "11335577");
        Occupation.insertOccupation(emf, 1L, 101, "2026-09-01", null);
        Occupation.insertOccupation(emf, 2L, 201, "2026-09-05", null);
        Payment.insertPayment(emf, 500.00, 500.00, "2026-09-02", "Paid", 1L);
        Payment.insertPayment(emf, 500.00, 250.00, "2026-09-06", "Partial", 2L);
        Warden.updateWarden(emf, 3, "30001011234567", "Omar", "Khaled", "Ibrahim", 2);
        Warden.updateWarden(emf, 4, "30101011234567", "Karim", "Tarek", "Samir", 1);
        Warden.deleteWarden(emf, 3);
        Warden.deleteWarden(emf, 4);
        System.out.println("Finished");
        emf.close();
    }
}