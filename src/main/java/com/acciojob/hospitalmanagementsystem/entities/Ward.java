package com.acciojob.hospitalmanagementsystem.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Ward")
public class Ward {
    @Id
    @Column
    private int wardId;

    @Column(nullable = false,unique = true)
    private String wardName;

    @Column
    private int wardCapacity;



}
