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

    @Column
    private int currentOccupancy;

    public Ward() {
        super();
    }

    public Ward(int wardId, String wardName, int wardCapacity, int currentOccupancy) {
        this.wardId = wardId;
        this.wardName = wardName;
        this.wardCapacity = wardCapacity;
        this.currentOccupancy = currentOccupancy;
    }

    public int getWardId() {
        return wardId;
    }

    public void setWardId(int wardId) {
        this.wardId = wardId;
    }

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public int getWardCapacity() {
        return wardCapacity;
    }

    public void setWardCapacity(int wardCapacity) {
        this.wardCapacity = wardCapacity;
    }

    public int getCurrentOccupancy() {
        return currentOccupancy;
    }

    public void setCurrentOccupancy(int currentOccupancy) {
        this.currentOccupancy = currentOccupancy;
    }
}
