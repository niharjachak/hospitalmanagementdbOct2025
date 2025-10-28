package com.acciojob.hospitalmanagementsystem.service;

import com.acciojob.hospitalmanagementsystem.entities.Ward;

import java.util.List;

public interface IWardService {

    String saveWard(Ward ward);

    List<Ward> getAllWards();

    Ward getWardById(int wardId);

    String deleteById(int wardId);

    String updateUsingPut(int wardId, Ward ward);

    String updateUsingPatch(int wardId, int currentOccupancy);

    String countWards();

}
