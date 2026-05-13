package Practice.ReportsStrategyPattern;

public class TestStrategy {
    public static void main(String[] args) {
        ReportGeneratorContext context=new ReportGeneratorContext();
        context.setReportGenerator(new HTMLReportGenerator());
        context.generateRequiredReport();

        context.setReportGenerator(new XMLReportGenerator());
        context.generateRequiredReport();
    }
}
