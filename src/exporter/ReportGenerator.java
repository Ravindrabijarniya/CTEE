package exporter;

import metrics.EngineStatistics;

public class ReportGenerator {

    private final CsvExporter csvExporter;

    private final TxtExporter txtExporter;

    public ReportGenerator() {

        csvExporter = new CsvExporter();

        txtExporter = new TxtExporter();

    }

    public void generateCsvReport(
            EngineStatistics statistics,
            String fileName) {

        csvExporter.export(statistics, fileName);

    }

    public void generateTxtReport(
            EngineStatistics statistics,
            String fileName) {

        txtExporter.export(statistics, fileName);

    }

}