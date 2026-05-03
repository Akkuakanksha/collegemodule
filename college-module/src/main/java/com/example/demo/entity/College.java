package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "college") // This creates a table named 'college' in PostgreSQL[cite: 2]
public class College {

    @Id // This makes 'id' the unique identifier for each college[cite: 2]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // This makes the ID count up automatically (1, 2, 3...)
    private long id;

    private String collegeName; // Field to store the college name[cite: 2]
    private String location;    // Field to store the location[cite: 2]
    private String collegeAdmin; // Field to store the administrator's name[cite: 2]

    // --- GETTERS AND SETTERS ---
    // These are like 'remote controls' that allow your program to read or change the data

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCollegeAdmin() {
        return collegeAdmin;
    }

    public void setCollegeAdmin(String collegeAdmin) {
        this.collegeAdmin = collegeAdmin;
    }
}