package com.example.rbim.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "households")
public class Household {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String householdNumber;
    private String headName;
    private String purok;
    private String barangay;
    private String municipality;

    // Constructor
    public Household(String householdNumber, String headName,
                     String purok, String barangay, String municipality) {
        this.householdNumber = householdNumber;
        this.headName = headName;
        this.purok = purok;
        this.barangay = barangay;
        this.municipality = municipality;
    }

    // Getters
    public int getId() { return id; }
    public String getHouseholdNumber() { return householdNumber; }
    public String getHeadName() { return headName; }
    public String getPurok() { return purok; }
    public String getBarangay() { return barangay; }
    public String getMunicipality() { return municipality; }

    // Setters
    public void setId(int id) { this.id = id; }
}