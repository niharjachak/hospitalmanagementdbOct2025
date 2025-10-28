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

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private String admissionDate;

    @Column(nullable = false)
    private boolean isAdmitted;

    public Patient() {
        super();
    }

    public Patient(int patientId, String patientName, String diseaseName,
                   int age, String gender, String admissionDate, boolean isAdmitted) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.diseaseName = diseaseName;
        this.age = age;
        this.gender = gender;
        this.admissionDate = admissionDate;
        this.isAdmitted = isAdmitted;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public boolean isAdmitted() {
        return isAdmitted;
    }

    public void setAdmitted(boolean admitted) {
        isAdmitted = admitted;
    }
}
