package com.shawn.vacationscheduler;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.view.View;
import android.Manifest;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.os.Build;
import android.app.AlarmManager;
import android.app.PendingIntent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.shawn.vacationscheduler.adapter.ExcursionAdapter;
import com.shawn.vacationscheduler.entities.Vacation;
import com.shawn.vacationscheduler.entities.Excursion;
import com.shawn.vacationscheduler.repository.VacationRepository;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.List;

public class VacationDetailsActivity extends AppCompatActivity {

    private EditText titleEditText;
    private EditText hotelEditText;
    private EditText startDateEditText;
    private EditText endDateEditText;

    private Button saveVacationButton;
    private Button deleteVacationButton;
    private Button setAlertsButton;
    private Button shareVacationButton;

    private Button addExcursionButton;

    private VacationRepository vacationRepository;

    private RecyclerView excursionsRecyclerView;

    private int vacationId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_details);

        titleEditText = findViewById(R.id.titleEditText);
        hotelEditText = findViewById(R.id.hotelEditText);
        startDateEditText = findViewById(R.id.startDateEditText);
        endDateEditText = findViewById(R.id.endDateEditText);

        startDateEditText.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String date = startDateEditText.getText().toString().trim();

                if (!date.isEmpty() && !DateValidationUtil.isValidDate(date)) {
                    startDateEditText.setError("Enter date as MM/dd/yyyy");
                }
            }
        });

        endDateEditText.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String date = endDateEditText.getText().toString().trim();

                if (!date.isEmpty() && !DateValidationUtil.isValidDate(date)) {
                    endDateEditText.setError("Enter date as MM/dd/yyyy");
                }
            }
        });

        saveVacationButton = findViewById(R.id.saveVacationButton);
        deleteVacationButton = findViewById(R.id.deleteVacationButton);
        setAlertsButton = findViewById(R.id.setAlertsButton);
        shareVacationButton = findViewById(R.id.shareVacationButton);
        addExcursionButton = findViewById(R.id.addExcursionButton);

        vacationRepository = new VacationRepository(getApplication());

        excursionsRecyclerView = findViewById(R.id.excursionsRecyclerView);
        excursionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        100
                );

            }

        }

        vacationId = getIntent().getIntExtra("vacationId", -1);

        if (vacationId != -1) {
            titleEditText.setText(getIntent().getStringExtra("title"));
            hotelEditText.setText(getIntent().getStringExtra("hotel"));
            startDateEditText.setText(getIntent().getStringExtra("startDate"));
            endDateEditText.setText(getIntent().getStringExtra("endDate"));

        }
        else {
            deleteVacationButton.setVisibility(View.GONE);
            addExcursionButton.setVisibility(View.GONE);
        }

        saveVacationButton.setOnClickListener(v -> {

            String title = titleEditText.getText().toString().trim();
            String hotel = hotelEditText.getText().toString().trim();
            String startDate = startDateEditText.getText().toString().trim();
            String endDate = endDateEditText.getText().toString().trim();

            if (title.isEmpty() || hotel.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
                Toast.makeText(this, "All fields are required.", Toast.LENGTH_SHORT).show();
                return;
            }

            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            dateFormat.setLenient(false);


            Date parsedStartDate;
            Date parsedEndDate;
            try {
                parsedStartDate = dateFormat.parse(startDate);
                parsedEndDate = dateFormat.parse(endDate);
            } catch (ParseException e) {
                Toast.makeText(this, "Please enter dates as MM/dd/yyyy.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!parsedEndDate.after(parsedStartDate)) {
                Toast.makeText(this, "End date must be after start date.", Toast.LENGTH_SHORT).show();
                return;
            }

            Vacation vacation = new Vacation(title, hotel, startDate, endDate);

            if (vacationId != -1) {
                vacation.setVacationId(vacationId);
                vacationRepository.update(vacation);
                Toast.makeText(this, "Vacation updated.", Toast.LENGTH_SHORT).show();
            } else {
                vacationRepository.insert(vacation);
                Toast.makeText(this, "Vacation saved.", Toast.LENGTH_SHORT).show();
            }

            finish();
        });

        setAlertsButton.setOnClickListener(v -> {

            if (vacationId == -1) {
                Toast.makeText(
                        this,
                        "Please save the vacation before setting alerts.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String title = titleEditText.getText().toString().trim();
            String startDate = startDateEditText.getText().toString().trim();
            String endDate = endDateEditText.getText().toString().trim();

            if (title.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
                Toast.makeText(
                        this,
                        "Title, start date, and end date are required to set alerts.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            SimpleDateFormat dateFormat =
                    new SimpleDateFormat("MM/dd/yyyy", Locale.US);

            dateFormat.setLenient(false);

            Date parsedStartDate;
            Date parsedEndDate;

            try {
                parsedStartDate = dateFormat.parse(startDate);
                parsedEndDate = dateFormat.parse(endDate);
            } catch (ParseException e) {
                Toast.makeText(
                        this,
                        "Please enter dates as MM/dd/yyyy.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (!parsedEndDate.after(parsedStartDate)) {
                Toast.makeText(
                        this,
                        "End date must be after start date.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(ALARM_SERVICE);

            Intent startIntent =
                    new Intent(this, VacationAlertReceiver.class);

            startIntent.putExtra("title", title);
            startIntent.putExtra("alertType", "starting");

            PendingIntent startPendingIntent = PendingIntent.getBroadcast(
                    this,
                    vacationId * 2,
                    startIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    parsedStartDate.getTime(),
                    startPendingIntent
            );

            Intent endIntent =
                    new Intent(this, VacationAlertReceiver.class);

            endIntent.putExtra("title", title);
            endIntent.putExtra("alertType", "ending");

            PendingIntent endPendingIntent = PendingIntent.getBroadcast(
                    this,
                    vacationId * 2 + 1,
                    endIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    parsedEndDate.getTime(),
                    endPendingIntent
            );

            Toast.makeText(
                    this,
                    "Vacation alerts set.",
                    Toast.LENGTH_SHORT
            ).show();

        });

        shareVacationButton.setOnClickListener(v -> {

            String title = titleEditText.getText().toString().trim();
            String hotel = hotelEditText.getText().toString().trim();
            String startDate = startDateEditText.getText().toString().trim();
            String endDate = endDateEditText.getText().toString().trim();

            String vacationDetails =
                    "Vacation: " + title +
                            "\nHotel/Place of Stay: " + hotel +
                            "\nStart Date: " + startDate +
                            "\nEnd Date: " + endDate;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, vacationDetails);

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share Vacation Details"
            ));


        });

        addExcursionButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(this, ExcursionDetailsActivity.class);

            intent.putExtra("vacationId", vacationId);

            intent.putExtra(
                    "vacationStartDate",
                    startDateEditText.getText().toString().trim()
            );

            intent.putExtra(
                    "vacationEndDate",
                    endDateEditText.getText().toString().trim()
            );

            startActivity(intent);
        });

        deleteVacationButton.setOnClickListener(v -> {

            new Thread(() -> {
                int excursionCount =
                        vacationRepository.getExcursionCountForVacation(vacationId);

                runOnUiThread(() -> {

                    if (excursionCount > 0) {
                        Toast.makeText(
                                this,
                                "Cannot delete a vacation with associated excursions.",
                                Toast.LENGTH_SHORT
                        ).show();

                    } else if (excursionCount == 0) {

                        Vacation vacation = new Vacation(
                                titleEditText.getText().toString().trim(),
                                hotelEditText.getText().toString().trim(),
                                startDateEditText.getText().toString().trim(),
                                endDateEditText.getText().toString().trim()
                        );

                        vacation.setVacationId(vacationId);
                        vacationRepository.delete(vacation);

                        Toast.makeText(
                                this,
                                "Vacation deleted.",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    } else {
                        Toast.makeText(
                                this,
                                "Unable to check associated excursions.",
                                Toast.LENGTH_SHORT
                        ).show();
                    }

                });

            }).start();

        });

    }

    @Override
    protected void onResume() {
        super.onResume();

        if (vacationId != -1) {
            loadExcursions();
        }
    }

    private void loadExcursions() {

        new Thread(() -> {

            List<Excursion> excursions =
                    vacationRepository.getExcursionsForVacation(vacationId);

            runOnUiThread(() -> {

                ExcursionAdapter excursionAdapter =
                        new ExcursionAdapter(excursions, excursion -> {
                            Intent intent =
                                    new Intent(this, ExcursionDetailsActivity.class);

                            intent.putExtra("vacationId", excursion.getVacationId());
                            intent.putExtra("excursionId", excursion.getExcursionId());
                            intent.putExtra("title", excursion.getTitle());
                            intent.putExtra("date", excursion.getDate());

                            intent.putExtra(
                                    "vacationStartDate",
                                    startDateEditText.getText().toString().trim()
                            );

                            intent.putExtra(
                                    "vacationEndDate",
                                    endDateEditText.getText().toString().trim()
                            );

                            startActivity(intent);
                        });

                excursionsRecyclerView.setAdapter(excursionAdapter);
            });

        }).start();
    }

}