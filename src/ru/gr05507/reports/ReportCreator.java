package ru.gr05507.reports;

import ru.gr05507.domain.Calculation;

public abstract class ReportCreator {
    protected abstract CalculationReport createReport(Calculation calculation);

    public final String generate(Calculation calculation) {
        CalculationReport report = createReport(calculation);
        return report.generate();
    }
}