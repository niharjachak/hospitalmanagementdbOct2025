package com.acciojob.hospitalmanagementsystem.controller;

import com.acciojob.hospitalmanagementsystem.entities.Patient;
import com.acciojob.hospitalmanagementsystem.service.IPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis/patient")
public class PatientController {

    @Autowired
    IPatientService patientService;

    @PostMapping("/savePatient")
    public String savePatient(@RequestBody Patient patient){

        return patientService.savePatient(patient);
    }

    @GetMapping("/getAll")
    public List<Patient>getAllPatients(){
        return patientService.getAllPatients();
    }

}
