package com.acciojob.hospitalmanagementsystem.controller;

import com.acciojob.hospitalmanagementsystem.entities.Ward;
import com.acciojob.hospitalmanagementsystem.service.IWardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis/ward")
public class WardController {

    @Autowired
    IWardService wardService;


    @PostMapping("/saveWard")
    public String saveWard( @RequestBody Ward ward){
        return wardService.saveWard(ward);
    }

    @GetMapping("/getAll")
    public List<Ward> getAllWards(){
        return wardService.getAllWards();
    }

    @GetMapping("/getById/{wardId}")
    public Ward getWardById(@PathVariable int wardId){
        return wardService.getWardById(wardId);
    }

    @DeleteMapping("/deleteById/{wardId}")
    public String deleteByWardId(@PathVariable int wardId){
        return wardService.deleteById(wardId);
    }

    @PutMapping("/updatePut/{wardId}")
    public String updateUsingPut(@PathVariable int wardId,@RequestBody Ward newWardReq){
        return wardService.updateUsingPut(wardId,newWardReq);
    }

    @PatchMapping("/updatePatch/{wardId}")
    public String updateUsingPatch(@PathVariable int wardId,@RequestParam int currOccupancy){
        return wardService.updateUsingPatch(wardId,currOccupancy);
    }


    @GetMapping("/count")
    public String countAllWards(){
        return wardService.countWards();
    }


}
