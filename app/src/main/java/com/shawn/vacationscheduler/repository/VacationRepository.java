package com.shawn.vacationscheduler.repository;

import android.app.Application;

import com.shawn.vacationscheduler.dao.VacationDAO;
import com.shawn.vacationscheduler.dao.ExcursionDAO;
import com.shawn.vacationscheduler.database.VacationDatabase;
import com.shawn.vacationscheduler.entities.Vacation;
import com.shawn.vacationscheduler.entities.Excursion;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VacationRepository {

    private VacationDAO vacationDAO;
    private ExcursionDAO excursionDAO;

    private static final ExecutorService databaseExecutor =
            Executors.newSingleThreadExecutor();

    public VacationRepository(Application application) {
        VacationDatabase database = VacationDatabase.getDatabase(application);
        vacationDAO = database.vacationDAO();
        excursionDAO = database.excursionDAO();
    }

    public void insert(Vacation vacation) {
        databaseExecutor.execute(() -> {
            vacationDAO.insert(vacation);
        });
    }

    public void insert(Excursion excursion) {
        databaseExecutor.execute(() -> {
            excursionDAO.insert(excursion);
        });
    }

    public void update(Vacation vacation) {
        databaseExecutor.execute(() -> {
            vacationDAO.update(vacation);
        });
    }

    public void update(Excursion excursion) {
        databaseExecutor.execute(() -> {
            excursionDAO.update(excursion);
        });
    }

    public void delete(Vacation vacation) {
        databaseExecutor.execute(() -> {
            vacationDAO.delete(vacation);
        });
    }

    public void delete(Excursion excursion) {
        databaseExecutor.execute(() -> {
            excursionDAO.delete(excursion);
        });
    }

    public int getExcursionCountForVacation(int vacationId) {
        try {
            return databaseExecutor.submit(() ->
                    excursionDAO.getExcursionCountForVacation(vacationId)
            ).get();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public List<Excursion> getExcursionsForVacation(int vacationId) {
        try {
            return databaseExecutor.submit(() ->
                    excursionDAO.getExcursionsForVacation(vacationId)
            ).get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Excursion> getAllExcursions() {
        try {
            return databaseExecutor.submit(() ->
                    excursionDAO.getAllExcursions()
            ).get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Vacation> getAllVacations() {
        try {
            return databaseExecutor.submit(() ->
                    vacationDAO.getAllVacations()
            ).get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public List<Vacation> searchVacations(String searchQuery) {
        try {
            return databaseExecutor.submit(() ->
                    vacationDAO.searchVacations(searchQuery)
            ).get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
