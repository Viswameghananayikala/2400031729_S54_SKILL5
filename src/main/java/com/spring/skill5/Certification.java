package com.spring.skill5;

import org.springframework.stereotype.Component;

// ============================================================
// TASK 1: Certification class with fields id, name, dateOfCompletion
// TASK 3: @Component to enable Spring detection
// ============================================================

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    // Constructor
    public Certification() {
        this.id = 1;
        this.name = "Java Full Stack";
        this.dateOfCompletion = "2024-03-15";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfCompletion() { return dateOfCompletion; }
    public void setDateOfCompletion(String dateOfCompletion) { this.dateOfCompletion = dateOfCompletion; }

    @Override
    public String toString() {
        return "\n  Certification ID       : " + id +
               "\n  Certification Name     : " + name +
               "\n  Date of Completion     : " + dateOfCompletion;
    }
}
