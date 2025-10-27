package com.acciojob.hospitalmanagementsystem.repository;

import com.acciojob.hospitalmanagementsystem.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// This is the data layer :- perfroms the database opertaions
public interface IPatientRepository extends JpaRepository<Patient, Integer> {
}
