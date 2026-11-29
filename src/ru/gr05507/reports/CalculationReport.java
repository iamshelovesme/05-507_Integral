package ru.gr05507.reports;

import ru.gr05507.domain.Calculation;

import java.util.Locale;

public abstract class CalculationReport {
    protected final Calculation calculation;

    protected CalculationReport(Calculation calculation) {
        if (calculation == null) {
            throw new IllegalArgumentException("Расчёт не задан");
        }
        this.calculation = calculation;
    }

    protected String commonPart() {
        String parameters = calculation.getParameters().isEmpty()
                ? "нет"
                : calculation.getParameters().toString();

        return String.format(Locale.US,
                "Формула: f(%s) = %s%n" +
                        "Переменная интегрирования: %s%n" +
                        "Параметры: %s%n" +
                        "Пределы интегрирования: [%.6f; %.6f]%n" +
                        "Метод: %s%n" +
                        "Количество интервалов: %d%n" +
                        "Значение интеграла: %.10f",
                calculation.getVariable(),
                calculation.getFormula(),
                calculation.getVariable(),
                parameters,
                calculation.getLower(),
                calculation.getUpper(),
                calculation.getMethod(),
                calculation.getIntervals(),
                calculation.getResult()
        );
    }

    public abstract String generate();
}