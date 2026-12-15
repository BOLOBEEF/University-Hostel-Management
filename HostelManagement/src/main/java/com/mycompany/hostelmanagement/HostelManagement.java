/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hostelmanagement;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author ELFA7L
 */
public class HostelManagement {

    public static void main(String[] args) {
        EntityManagerFactory emf1 = Persistence.createEntityManagerFactory("hostelmanagement");
        Warden.insertWarden(emf1, 4, "29901011234567", "Ahmed", "Mohamed", "Ali", 1);
        Warden.insertWarden(emf1, 5, "25441011234567", "Gamal", "Ahmed", "Alaa", 1);
        Room.insertRoom(emf1, 3, "Master", "active", 2);
         Room.insertRoom(emf1, 2, "single", "inactive", 4);
        emf1.close();
    }
}
