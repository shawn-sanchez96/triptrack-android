package com.shawn.vacationscheduler.reports;

public class VacationSummaryReport extends TravelReport {

    public VacationSummaryReport() {
        super("Vacation Summary Report");
    }

    @Override
    public String getReportDescription() {
        return "Summary of stored vacation records";
    }
}
