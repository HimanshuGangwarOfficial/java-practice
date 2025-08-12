package dev.himanshu.designpatterns.structural.proxy;

public class ReportGeneratorImplProxy implements ReportGenerator{

    ReportGenerator reportGenerator;
    Role role;

    public ReportGeneratorImplProxy(Role role) {
        this.role = role;
    }

    @Override
    public void displayReportTemplate(String reportFormat, int reportEntries) {
        System.out.println("ReportGeneratorImplProxy: Displaying blank report template in " + reportFormat + " format with " + reportEntries + " entries");
    }

    @Override
    public void generateComplexReport(String reportFormat, int reportEntries) {  // Virtual Proxy
        if(reportGenerator==null)
            reportGenerator = new ReportGeneratorImpl();
        reportGenerator.generateComplexReport(reportFormat,reportEntries);
    }

    @Override
    public void generateSensitiveReport() {  // Protection Proxy
        if(role.getRole().equals("Manager")){
            if(reportGenerator==null)
                reportGenerator = new ReportGeneratorImpl();
            reportGenerator.generateSensitiveReport();
        }
        else{
            System.out.println("You are not authorized to access sensitive reports.");
        }
    }
}
