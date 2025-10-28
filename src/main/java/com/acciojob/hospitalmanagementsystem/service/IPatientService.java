package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Patient;

import java.util.List;

public interface IPatientService {

    String savePatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(int patientId);
    String deletePatientById(int patientId);
    String updatePatientUsingPut(int patientId, Patient updatedPatient);
    String updatePatientUsingPatch(int patientId,String diseaseName,boolean isAdmitted);
    String countPatients();


}
