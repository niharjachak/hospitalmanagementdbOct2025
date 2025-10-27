package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Patient;

import java.util.List;

public interface IPatientService {

    String savePatient(Patient patient);
    List<Patient> getAllPatients();
}
