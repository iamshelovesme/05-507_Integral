package ru.gr05507.reports;

import ru.gr05507.domain.Calculation;

public class ShortReport extends CalculationReport {
    public ShortReport(Calculation calculation) {
        super(calculation);
    }

    @Override
    public String generate() {
        return "КРАТКИЙ ОТЧЁТ\n\n" + commonPart();
    }
}