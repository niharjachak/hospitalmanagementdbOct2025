package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Patient;
import com.acciojob.hospitalmanagementsystem.repository.IPatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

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

    @Override
    public Patient getPatientById(int patientId) {

        Optional<Patient> patientOption = patientRepository.findById(patientId);

        return patientOption.orElse(null);
    }

    @Override
    public String deletePatientById(int patientId) {

        boolean existsPatient= patientRepository.existsById(patientId);

        if(existsPatient){
            patientRepository.deleteById(patientId);
            return "Patient with patientId: "+patientId+" deleted successfully !";

        }
        return "Patient with patientId "+patientId+" does not exist!";
    }

    @Override
    public String updatePatientUsingPut(int patientId, Patient updatedPatient) {
        // find the patient
        Patient patientExists= getPatientById(patientId);

        if(patientExists!=null ){
            patientRepository.save(updatedPatient);
            return "Patient Updated Successfully! ";
        }
        return "Patient with patientId: "+patientId+" not found!";
    }

    @Override
    public String updatePatientUsingPatch(int patientId,String diseaseName,boolean isAdmitted) {
        // find the patient
        Patient patient= getPatientById(patientId);

        //if present update
        if(patient!=null ){

            patient.setDiseaseName(diseaseName);
            patient.setAdmitted(isAdmitted);
            patientRepository.save(patient);
            return "Patient Updated Successfully! ";
        }

        //else false
        return "Patient with patientId: "+patientId+" not found!";
    }

    @Override
    public String countPatients() {
        long count = patientRepository.count();
        return "There are "+count+" patients";
    }

}
