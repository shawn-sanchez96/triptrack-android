package com.shawn.vacationscheduler;
import com.shawn.vacationscheduler.entities.Vacation;
import com.shawn.vacationscheduler.repository.VacationRepository;
import com.shawn.vacationscheduler.reports.TravelReport;
import com.shawn.vacationscheduler.reports.VacationSummaryReport;

import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VacationReportActivity extends AppCompatActivity {

    private TextView reportTitleTextView;
    private TextView reportDescriptionTextView;
    private TextView reportTimestampTextView;
    private TableLayout vacationReportTable;
    private VacationRepository vacationRepository;
    private TravelReport travelReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_report);

        travelReport = new VacationSummaryReport();

        reportTitleTextView = findViewById(R.id.reportTitleTextView);
        reportDescriptionTextView =
                findViewById(R.id.reportDescriptionTextView);

        reportTimestampTextView = findViewById(R.id.reportTimestampTextView);
        vacationReportTable = findViewById(R.id.vacationReportTable);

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

        loadVacationReport();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadVacationReport() {
        new Thread(() -> {
            List<Vacation> vacations = vacationRepository.getAllVacations();

            runOnUiThread(() -> {
                if (vacations != null) {
                    for (Vacation vacation : vacations) {
                        TableRow row = new TableRow(this);

                        TextView vacationTextView =
                                createReportCell(vacation.getTitle(), 95);
                        TextView hotelTextView =
                                createReportCell(vacation.getHotel(), 105);
                        TextView startTextView =
                                createReportCell(vacation.getStartDate(), 80);
                        TextView endTextView =
                                createReportCell(vacation.getEndDate(), 80);

                        row.addView(vacationTextView);
                        row.addView(hotelTextView);
                        row.addView(startTextView);
                        row.addView(endTextView);

                        vacationReportTable.addView(row);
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