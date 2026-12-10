package com.shawn.vacationscheduler.reports;

public abstract class TravelReport {

    private String reportTitle;

    public TravelReport(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public String getReportTitle() {
        return reportTitle;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public abstract String getReportDescription();
}
