package Practice.ReportsStrategyPattern;

public class XMLReportGenerator implements ReportGenerator{
    @Override
    public void generateReport() {
        System.out.println("Generate XML Reports");
    }
}
