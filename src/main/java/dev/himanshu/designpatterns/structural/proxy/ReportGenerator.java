package dev.himanshu.designpatterns.structural.proxy;

public interface ReportGenerator {

    void displayReportTemplate(String reportFormat,int reportEntries);
    void generateComplexReport(String reportFormat,int reportEntries);
    void generateSensitiveReport();
}
