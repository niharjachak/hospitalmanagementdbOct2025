package com.acciojob.hospitalmanagementsystem.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Patient")
public class Patient {

    @Id
    @Column
    private  int patientId;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String diseaseName;

    @Column
    private int age;

    public Patient() {
        super();
    }

    public Patient(int patientId, String diseaseName, int age) {
        this.patientId = patientId;
        this.diseaseName = diseaseName;
        this.age = age;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
