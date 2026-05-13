package Practice.ReportsStrategyPattern;

public class ReportGeneratorContext {
    ReportGenerator reportGenerator;

    public void setReportGenerator(ReportGenerator reportGenerator){
        this.reportGenerator=reportGenerator;
    }

    public void generateRequiredReport(){
        reportGenerator.generateReport();
    }
}
