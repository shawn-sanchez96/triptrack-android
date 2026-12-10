package com.shawn.vacationscheduler.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.shawn.vacationscheduler.dao.VacationDAO;
import com.shawn.vacationscheduler.dao.ExcursionDAO;
import com.shawn.vacationscheduler.entities.Vacation;
import com.shawn.vacationscheduler.entities.Excursion;

@Database(entities = {Vacation.class, Excursion.class}, version = 2, exportSchema = false)
public abstract class VacationDatabase extends RoomDatabase {

    public abstract VacationDAO vacationDAO();
    public abstract ExcursionDAO excursionDAO();

    private static volatile VacationDatabase INSTANCE;

    public static VacationDatabase getDatabase(final Context context) {

        if (INSTANCE == null) {
            synchronized (VacationDatabase.class) {
                INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        VacationDatabase.class,
                        "vacation_database"
                ).build();
            }
        }
        return INSTANCE;
    }
}
