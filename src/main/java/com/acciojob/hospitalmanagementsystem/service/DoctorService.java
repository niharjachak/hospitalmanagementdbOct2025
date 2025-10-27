package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Doctor;
import com.acciojob.hospitalmanagementsystem.repository.IDoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired  // this annotation is used for creating bean inside IOC Container as and when required
    IDoctorRepository doctorRepository;

    public String saveDoctor(Doctor doctor){
        doctorRepository.save(doctor);
        return "Doctor Saved Succesfully";
    }

    public List<Doctor>getAllDoctors(){
        List<Doctor> doctors= doctorRepository.findAll();
        return  doctors;
    }

}
