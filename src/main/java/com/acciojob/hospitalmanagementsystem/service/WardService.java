package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Ward;
import com.acciojob.hospitalmanagementsystem.repository.IWardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WardService implements  IWardService{

    @Autowired
    IWardRepository wardRepository;

    @Override
    public String saveWard(Ward ward) {
        wardRepository.save(ward);
        return "Ward added Successfully !";
    }

    @Override
    public List<Ward> getAllWards() {
        return wardRepository.findAll();
    }

    @Override
    public Ward getWardById(int wardId) {
        Optional<Ward> optionalWard= wardRepository.findById(wardId);

        return optionalWard.orElse(null);
    }

    @Override
    public String deleteById(int wardId) {
        if(wardRepository.existsById(wardId)){
            wardRepository.deleteById(wardId);
            return "Ward Deleted Succesfully! ";
        }
        else{
            return "Ward with wardId: "+wardId+" doesn't exist ! ";
        }
    }

    @Override
    public String updateUsingPut(int wardId, Ward newWard) {
        Ward exists = getWardById(wardId);

        if(exists!=null){
            wardRepository.save(newWard);
            return "Ward updated successfully !";
        }
        else{
            return "Ward with wardId: "+wardId+" does not exist!";

        }

    }

    @Override
    public String updateUsingPatch(int wardId, int currentOccupancy) {
        Ward exists = getWardById(wardId);

        if(exists!=null){
            exists.setCurrentOccupancy(currentOccupancy);
            wardRepository.save(exists);
            return "Ward updated successfully !";
        }
        else{
            return "Ward with wardId: "+wardId+" does not exist!";

        }

    }

    @Override
    public String countWards() {
        long count = wardRepository.count();
        return  "There are "+count+" wards. ";
    }


}
