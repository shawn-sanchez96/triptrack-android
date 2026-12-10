package com.shawn.vacationscheduler;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.shawn.vacationscheduler.adapter.VacationAdapter;
import com.shawn.vacationscheduler.entities.Vacation;
import com.shawn.vacationscheduler.repository.VacationRepository;

import java.util.ArrayList;
import java.util.List;

public class VacationListActivity extends AppCompatActivity {

    private Button addVacationButton;
    private RecyclerView vacationRecyclerView;
    private VacationAdapter vacationAdapter;
    private VacationRepository vacationRepository;
    private EditText vacationSearchEditText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_list);

        vacationRecyclerView = findViewById(R.id.vacationRecyclerView);
        vacationSearchEditText = findViewById(R.id.vacationSearchEditText);
        addVacationButton = findViewById(R.id.addVacationButton);

        vacationRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        vacationAdapter = new VacationAdapter(new ArrayList<>(), vacation -> {
            Intent intent = new Intent(VacationListActivity.this, VacationDetailsActivity.class);
            intent.putExtra("vacationId", vacation.getVacationId());
            intent.putExtra("title", vacation.getTitle());
            intent.putExtra("hotel", vacation.getHotel());
            intent.putExtra("startDate", vacation.getStartDate());
            intent.putExtra("endDate", vacation.getEndDate());
            startActivity(intent);
        });

        vacationRecyclerView.setAdapter(vacationAdapter);

        vacationRepository = new VacationRepository(getApplication());

        vacationSearchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchVacations(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        addVacationButton.setOnClickListener(v -> {
            Intent intent = new Intent(VacationListActivity.this, VacationDetailsActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadVacations();
    }

    private void loadVacations() {
        new Thread(() -> {
            List<Vacation> vacations = vacationRepository.getAllVacations();

            runOnUiThread(() -> {
                if (vacations != null) {
                    vacationAdapter.setVacations(vacations);
                }
            });
        }).start();
    }

    private void searchVacations(String searchQuery) {
        if (searchQuery.trim().isEmpty()) {
            loadVacations();
            return;
        }

        new Thread(() -> {
            List<Vacation> vacations = vacationRepository.searchVacations(searchQuery.trim());

            runOnUiThread(() -> {
                if (vacations != null) {
                    vacationAdapter.setVacations(vacations);
                }
            });
        }).start();
    }

}