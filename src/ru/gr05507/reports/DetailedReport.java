package ru.gr05507.reports;

import ru.gr05507.domain.Calculation;

import java.util.Locale;

public class DetailedReport extends CalculationReport {
    public DetailedReport(Calculation calculation) {
        super(calculation);
    }

    @Override
    public String generate() {
        String time = String.format(Locale.US,
                "%.3f мс (%d нс)",
                calculation.getElapsedNanoTime() / 1_000_000.0,
                calculation.getElapsedNanoTime()
        );

        return "ПОДРОБНЫЙ ОТЧЁТ\n\n" + commonPart()
                + "\nВремя вычисления интеграла: " + time;
    }
}