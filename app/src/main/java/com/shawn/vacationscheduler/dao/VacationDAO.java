package com.shawn.vacationscheduler.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.shawn.vacationscheduler.entities.Vacation;

import java.util.List;

@Dao
public interface VacationDAO {

    @Insert
    void insert(Vacation vacation);

    @Update
    void update(Vacation vacation);

    @Delete
    void delete(Vacation vacation);

    @Query("SELECT * FROM vacations")
    List<Vacation> getAllVacations();

    @Query("SELECT * FROM vacations WHERE title LIKE '%' || :searchQuery || '%' COLLATE NOCASE OR hotel LIKE '%' || :searchQuery || '%' COLLATE NOCASE")
    List<Vacation> searchVacations(String searchQuery);
}

