package com.acciojob.hospitalmanagementsystem.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // represents an entity/model class which is directly creating the database
//schema or table
@Table(name="doctor") // specifies the table name in db by default-className
public class Doctor {

    @Id // primary Key of db table
    @Column(name="doctId") // creates a column with mentioned name
    private int doctId;

    @Column(name="doctName", nullable = false) // not null values
    private String doctName;

    @Column(name="email",nullable = false,unique = true) // not null and unique values only
    private String email;

    @Column(name="specialization",nullable = false)
    private String specialization;

    @Column(name="dob",nullable = false)
    private String dob;

    @Column(name="mobileNumber", nullable = false, unique = true)
    private long mobileNumber;


    public int getDoctId() {
        return doctId;
    }

    public void setDoctId(int doctId) {
        this.doctId = doctId;
    }

    public String getDoctName() {
        return doctName;
    }

    public void setDoctName(String doctName) {
        this.doctName = doctName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
