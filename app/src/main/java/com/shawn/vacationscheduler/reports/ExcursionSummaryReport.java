package com.shawn.vacationscheduler.reports;

public class ExcursionSummaryReport extends TravelReport {

    public ExcursionSummaryReport() {
        super("Excursion Summary Report");
    }

    @Override
    public String getReportDescription() {
        return "Summary of stored excursion records";
    }
}
