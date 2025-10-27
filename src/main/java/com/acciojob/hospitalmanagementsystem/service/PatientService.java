package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Patient;
import com.acciojob.hospitalmanagementsystem.repository.IPatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
// This is the service layer
public class PatientService implements  IPatientService{

    @Autowired
    IPatientRepository patientRepository;

    @Override
    public String savePatient(Patient patient) {

        patientRepository.save( patient);
        return "Patient Saved Succesfully";
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
}
