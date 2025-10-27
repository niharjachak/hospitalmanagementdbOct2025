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

}
