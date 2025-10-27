package com.acciojob.hospitalmanagementsystem.repository;

import com.acciojob.hospitalmanagementsystem.entities.Ward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// This is the data layer :- perfroms the database opertaions
public interface IWardRepository extends JpaRepository<Ward, Integer> {
}
