
package com.mycompany.hostelmanagement;
import jakarta.persistence.*;
import java.util.ArrayList;


/**
 *
 * @author Osama
 */
@Entity
@Table(name = "DEPARTMENT")
public class Department {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long Department_id;

@Column(name = "Department_name",nullable = false , length =100)
private String Department_name;
public Department() {
}
public Department( String Department_name ){
    this.Department_name=Department_name;
}
public void set_Department_id(long Department_id){
    this.Department_id=Department_id;
}
public long get_Department_id(){return Department_id;}

public void set_Department_name(String Department_name){this.Department_name=Department_name;}

public String get_Department_name(){return Department_name;}
}

