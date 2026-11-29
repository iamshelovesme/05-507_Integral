package ru.gr05507.reports;

import ru.gr05507.domain.Calculation;

public class DetailedReportCreator extends ReportCreator {
    @Override
    protected CalculationReport createReport(Calculation calculation) {
        return new DetailedReport(calculation);
    }
}