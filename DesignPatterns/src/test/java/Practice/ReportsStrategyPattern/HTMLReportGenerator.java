package Practice.ReportsStrategyPattern;

public class HTMLReportGenerator implements ReportGenerator{
    @Override
    public void generateReport() {
        System.out.println("Generate HTMl Reports");
    }
}
