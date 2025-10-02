package com.example.LMS.library;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Library {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String department;
    private String location;

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }



    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }


    public Integer getId() {
        return id;
    }

    public void setid(Integer id) {
        this.id = id;
    }
}
