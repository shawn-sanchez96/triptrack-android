package com.shawn.vacationscheduler;

import com.shawn.vacationscheduler.repository.VacationRepository;
import com.shawn.vacationscheduler.entities.Excursion;

import android.os.Bundle;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.view.View;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ExcursionDetailsActivity extends AppCompatActivity {

    private EditText excursionTitleEditText;
    private EditText excursionDateEditText;

    private Button saveExcursionButton;
    private Button deleteExcursionButton;
    private Button setExcursionAlertButton;

    private VacationRepository vacationRepository;

    private int vacationId = -1;
    private int excursionId = -1;

    private String vacationStartDate;
    private String vacationEndDate;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_excursion_details);

        excursionTitleEditText = findViewById(R.id.excursionTitleEditText);
        excursionDateEditText = findViewById(R.id.excursionDateEditText);

        saveExcursionButton = findViewById(R.id.saveExcursionButton);
        deleteExcursionButton = findViewById(R.id.deleteExcursionButton);

        setExcursionAlertButton = findViewById(R.id.setExcursionAlertButton);

        vacationRepository = new VacationRepository(getApplication());

        vacationId = getIntent().getIntExtra("vacationId", -1);
        excursionId = getIntent().getIntExtra("excursionId", -1);

        vacationStartDate = getIntent().getStringExtra("vacationStartDate");
        vacationEndDate = getIntent().getStringExtra("vacationEndDate");

        if (excursionId == -1) {
            deleteExcursionButton.setVisibility(View.GONE);
        } else {
            excursionTitleEditText.setText(getIntent().getStringExtra("title"));
            excursionDateEditText.setText(getIntent().getStringExtra("date"));
        }

        saveExcursionButton.setOnClickListener(v -> {

            String title = excursionTitleEditText.getText().toString().trim();
            String date = excursionDateEditText.getText().toString().trim();

            if (title.isEmpty() || date.isEmpty()) {
                Toast.makeText(
                        this,
                        "Please enter an excursion title and date.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            SimpleDateFormat dateFormat =
                    new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            dateFormat.setLenient(false);

            Date parsedExcursionDate;

            try {
                parsedExcursionDate = dateFormat.parse(date);
            } catch (ParseException e) {
                Toast.makeText(
                        this,
                        "Please enter the date as MM/dd/yyyy.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            Date parsedVacationStartDate;
            Date parsedVacationEndDate;

            try {
                parsedVacationStartDate = dateFormat.parse(vacationStartDate);
                parsedVacationEndDate = dateFormat.parse(vacationEndDate);
            } catch (ParseException e) {
                Toast.makeText(
                        this,
                        "Unable to validate the vacation dates.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (parsedExcursionDate.before(parsedVacationStartDate)
                    || parsedExcursionDate.after(parsedVacationEndDate)) {

                Toast.makeText(
                        this,
                        "Excursion date must be during the associated vacation.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            Excursion excursion = new Excursion(
                    vacationId,
                    title,
                    date
            );

            if (excursionId != -1) {
                excursion.setExcursionId(excursionId);
                vacationRepository.update(excursion);

                Toast.makeText(
                        this,
                        "Excursion updated.",
                        Toast.LENGTH_SHORT
                ).show();

            } else {
                vacationRepository.insert(excursion);

                Toast.makeText(
                        this,
                        "Excursion saved.",
                        Toast.LENGTH_SHORT
                ).show();
            }

            finish();

        });

        setExcursionAlertButton.setOnClickListener(v -> {

            if (excursionId == -1) {
                Toast.makeText(
                        this,
                        "Please save the excursion before setting an alert.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String title = excursionTitleEditText.getText().toString().trim();
            String date = excursionDateEditText.getText().toString().trim();

            if (title.isEmpty() || date.isEmpty()) {
                Toast.makeText(
                        this,
                        "Please enter an excursion title and date before setting an alert.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            SimpleDateFormat dateFormat =
                    new SimpleDateFormat("MM/dd/yyyy", Locale.US);

            dateFormat.setLenient(false);

            Date parsedExcursionDate;

            try {
                parsedExcursionDate = dateFormat.parse(date);
            } catch (ParseException e) {
                Toast.makeText(
                        this,
                        "Please enter the date as MM/dd/yyyy.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(ALARM_SERVICE);

            Intent alertIntent =
                    new Intent(this, VacationAlertReceiver.class);

            alertIntent.putExtra("title", title);
            alertIntent.putExtra("alertType", "scheduled today");

            PendingIntent alertPendingIntent = PendingIntent.getBroadcast(
                    this,
                    excursionId,
                    alertIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    parsedExcursionDate.getTime(),
                    alertPendingIntent
            );

            Toast.makeText(
                    this,
                    "Excursion alert set.",
                    Toast.LENGTH_SHORT
            ).show();

        });

        deleteExcursionButton.setOnClickListener(v -> {

            String title = excursionTitleEditText.getText().toString().trim();
            String date = excursionDateEditText.getText().toString().trim();

            Excursion excursion = new Excursion(
                    vacationId,
                    title,
                    date
            );

            excursion.setExcursionId(excursionId);

            vacationRepository.delete(excursion);

            Toast.makeText(
                    this,
                    "Excursion deleted.",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}