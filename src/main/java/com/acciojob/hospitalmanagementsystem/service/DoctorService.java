package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Doctor;
import com.acciojob.hospitalmanagementsystem.repository.IDoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Doctor getDoctorById(int doctorId){
        Optional<Doctor> optionalDoctor =doctorRepository.findById(doctorId);

        if(optionalDoctor.isPresent()){
            return optionalDoctor.get();
        }
        else{
            return null;
        }

    }

    public String countDoctors(){
       long doctorCount=  doctorRepository.count();
       return "There are " +doctorCount+" doctors";
    }

    public String deleteDoctorById(int doctId){
        doctorRepository.deleteById(doctId);

        return "Doctor with ID: "+doctId+" is deleted succesfully! ";
    }

    // PUT mapping is used for COMPLETE UPDATE OF CLASS!

    public String updateDoctorUsingPut(int doctId, Doctor newDoctorRequest){

        //find doctor with id
        //if present update
        //else not possible

        Doctor doctorExists= getDoctorById(doctId);

        if(doctorExists!=null ){
            doctorRepository.save(newDoctorRequest);
            return "Doctor Updated Succesfully";
        }
        else{
            //cannnot update nonexisting doctor
            return "No Doctor with id: "+doctId+" found!";
        }

    }
    //UPDATE USING PATCH i can add ONE or MORE THAN ONE paramters to update
    public String updateDoctorUsingPatch (int doctId, String specialization){

        //find doctor with id
        //if present update
        //else not possible

        Doctor existingdoctor =getDoctorById(doctId);
        if(existingdoctor!=null){
            //proceed to update
            existingdoctor.setSpecialization(specialization);
            doctorRepository.save(existingdoctor);

            return "Doctor Updated Succesfully!";

        }
        else{
            //cannnot update nonexisting doctor
            return "No Doctor with id: "+doctId+" found!";
        }

    }




}
