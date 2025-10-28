package com.acciojob.hospitalmanagementsystem.controller;

import com.acciojob.hospitalmanagementsystem.entities.Doctor;
import com.acciojob.hospitalmanagementsystem.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController   // stores all apis
//@Controller
//ResponseBody
@RequestMapping("/apis/doctor")
public class DoctorController {

    @Autowired
    DoctorService doctorService;

    @PostMapping("/saveDoctor")
    public String saveDoctor(@RequestBody Doctor doctor){ // requestbody annotation should be provided orelse api pushes null values
        return doctorService.saveDoctor(doctor);
    }

    @GetMapping("/getAll")
    public List<Doctor>getAllDoctors(){
        return doctorService.getAllDoctors();
    }

    @GetMapping("/getById/{doctId}")
    public Doctor getDoctorById(@PathVariable int doctId){
        Doctor doctor = doctorService.getDoctorById(doctId);
        return doctor;
    }


    @GetMapping("/count")
    public String countDoctors(){

        return doctorService.countDoctors();
    }

    @DeleteMapping("/deleteById/{doctId}")
    public String deleteDoctorById(@PathVariable  int doctId){
        return doctorService.deleteDoctorById(doctId);

    }
    @PutMapping("/updatePut/{doctId}")
    public String updateDcotorUsingPut(@PathVariable int doctId ,@RequestBody Doctor newDoctRequest){

        return doctorService.updateDoctorUsingPut(doctId,newDoctRequest);
    }


    //RequestParam is preferred for passing data /parameters promoting security as id should not be
    //visible in url
    @PatchMapping("/updatePatch/{doctId}")
    public String updateDcotorUsingPatch(@PathVariable int doctId ,@RequestParam String newEmail){

        return doctorService.updateDoctorUsingPatch(doctId,newEmail);
    }


}

