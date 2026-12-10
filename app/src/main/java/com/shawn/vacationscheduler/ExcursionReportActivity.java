package com.shawn.vacationscheduler;

import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.TableRow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.shawn.vacationscheduler.repository.VacationRepository;
import com.shawn.vacationscheduler.reports.ExcursionSummaryReport;
import com.shawn.vacationscheduler.reports.TravelReport;
import com.shawn.vacationscheduler.entities.Excursion;
import com.shawn.vacationscheduler.entities.Vacation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.List;

public class ExcursionReportActivity extends AppCompatActivity {

    private TextView reportTitleTextView;
    private TextView reportDescriptionTextView;
    private TextView reportTimestampTextView;
    private TableLayout excursionReportTable;
    private VacationRepository vacationRepository;
    private TravelReport travelReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_excursion_report);

        travelReport = new ExcursionSummaryReport();

        reportTitleTextView = findViewById(R.id.reportTitleTextView);
        reportDescriptionTextView = findViewById(R.id.reportDescriptionTextView);
        reportTimestampTextView = findViewById(R.id.reportTimestampTextView);
        excursionReportTable = findViewById(R.id.excursionReportTable);

        reportTitleTextView.setText(travelReport.getReportTitle());

        reportDescriptionTextView.setText(
                travelReport.getReportDescription()
        );

        vacationRepository = new VacationRepository(getApplication());

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("MMMM d, yyyy h:mm a", Locale.getDefault());

        String generatedTime = dateFormat.format(new Date());

        reportTimestampTextView.setText(
                getString(R.string.report_generated, generatedTime)
        );

        loadExcursionReport();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadExcursionReport() {
        new Thread(() -> {
            List<Excursion> excursions = vacationRepository.getAllExcursions();
            List<Vacation> vacations = vacationRepository.getAllVacations();

            runOnUiThread(() -> {
                if (excursions != null && vacations != null) {
                    for (Excursion excursion : excursions) {

                        String vacationTitle = "Unknown";

                        for (Vacation vacation : vacations) {
                            if (vacation.getVacationId() == excursion.getVacationId()) {
                                vacationTitle = vacation.getTitle();
                                break;
                            }
                        }

                        TableRow row = new TableRow(this);

                        TextView excursionTextView =
                                createReportCell(excursion.getTitle(), 130);

                        TextView dateTextView =
                                createReportCell(excursion.getDate(), 90);

                        TextView vacationTextView =
                                createReportCell(vacationTitle, 140);

                        row.addView(excursionTextView);
                        row.addView(dateTextView);
                        row.addView(vacationTextView);

                        excursionReportTable.addView(row);
                    }
                }
            });
        }).start();
    }

    private TextView createReportCell(String text, int widthDp) {
        TextView textView = new TextView(this);

        int widthPx =
                (int) (widthDp * getResources().getDisplayMetrics().density);
        int paddingPx =
                (int) (4 * getResources().getDisplayMetrics().density);

        textView.setWidth(widthPx);
        textView.setPadding(paddingPx, paddingPx, paddingPx, paddingPx);
        textView.setText(text);

        return textView;
    }
}