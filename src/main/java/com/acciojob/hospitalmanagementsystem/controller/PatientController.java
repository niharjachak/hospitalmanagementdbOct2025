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

    @GetMapping("/getById/{patientId}")
    public Patient getPatientById(@PathVariable int patientId){
        return patientService.getPatientById(patientId);
    }


    @DeleteMapping("/deleteById/{patientId}")
    public String deletePatientById(@PathVariable  int patientId){
        return patientService.deletePatientById(patientId);
    }

    @PutMapping("updatePut/{patientId}")
    public String updatePatientUsingPut(@PathVariable int patientId, @RequestBody Patient patientUpdate){
        return patientService.updatePatientUsingPut(patientId,patientUpdate);
    }

    @PatchMapping("/updatePatch/{patientId}")
    public String updatePatientUsingPatch(@PathVariable int patientId, @RequestParam String diseaseName,
                                          @RequestParam boolean isAdmitted){

        return patientService.updatePatientUsingPatch(patientId,diseaseName,isAdmitted);
    }

    @GetMapping("/count")
    public String countPatients(){
        return patientService.countPatients();
    }


}
