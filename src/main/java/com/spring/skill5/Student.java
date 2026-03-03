package com.spring.skill5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// ============================================================
// TASK 2: Student class with fields id, name, gender, certification
// TASK 3: @Component to enable Spring detection
// TASK 4: @Autowired to inject Certification object
// ============================================================

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    // TASK 4: @Autowired - Field Injection of Certification object
    @Autowired
    private Certification certification;

    // Default Constructor
    public Student() {
        this.id = 101;
        this.name = "Meghana";
        this.gender = "Female";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Certification getCertification() { return certification; }
    public void setCertification(Certification certification) { this.certification = certification; }

    // Display all details including Certification
    public void displayInfo() {
        System.out.println("------------------------------------");
        System.out.println("Student ID     : " + id);
        System.out.println("Student Name   : " + name);
        System.out.println("Gender         : " + gender);
        System.out.println("Certification  : " + certification);
        System.out.println("------------------------------------");
    }
}
