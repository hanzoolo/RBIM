package com.example.rbim.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface HouseholdDao {

    @Insert
    void insert(Household household);

    @Update
    void update(Household household);

    @Delete
    void delete(Household household);

    @Query("SELECT * FROM households")
    List<Household> getAllHouseholds();

    @Query("SELECT * FROM households WHERE id = :id")
    Household getHouseholdById(int id);
}