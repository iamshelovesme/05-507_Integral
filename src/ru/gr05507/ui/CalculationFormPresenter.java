package ru.gr05507.ui;

import ru.gr05507.application.CalculationService;
import ru.gr05507.domain.FunctionDefinition;

import java.util.LinkedHashMap;
import java.util.Map;

public class CalculationFormPresenter {
    private final CalculatorView view;
    private final CalculationService service;

    public CalculationFormPresenter(CalculatorView view, CalculationService service) {
        this.view = view;
        this.service = service;
    }

    public boolean calculateClicked() {
        try {
            String formula = view.getFormula().trim();
            if (formula.isEmpty()) {
                throw new IllegalArgumentException("Введите формулу, например a*t^2+b");
            }

            String variable = view.getVariableName();
            if (variable == null || variable.isBlank()) {
                throw new IllegalArgumentException("Введите имя переменной интегрирования");
            }
            variable = variable.trim();

            double lower = parseNumber(view.getLowerText(), "Нижний предел");
            double upper = parseNumber(view.getUpperText(), "Верхний предел");
            int intervals = parseInteger(view.getIntervalsText(), "Число отрезков");

            Map<String, Double> parameters = parseParameters(view.getParametersText(), variable);
            FunctionDefinition.Builder builder = FunctionDefinition.builder(formula)
                    .variable(variable);

            for (Map.Entry<String, Double> parameter : parameters.entrySet()) {
                builder.parameter(parameter.getKey(), parameter.getValue());
            }

            service.calculate(builder.build(), lower, upper, intervals, view.getMethod());
            view.clearForm();
            return true;
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
            return false;
        }
    }

    // Формат строки: a=3; b=5. Точка и запятая допускаются в числах.
    private Map<String, Double> parseParameters(String text, String variable) {
        Map<String, Double> parameters = new LinkedHashMap<>();
        if (text == null || text.isBlank()) {
            return parameters;
        }

        String[] entries = text.split(";");
        for (String entry : entries) {
            if (entry.isBlank()) {
                continue;
            }

            String[] pair = entry.split("=", -1);
            if (pair.length != 2 || pair[0].isBlank() || pair[1].isBlank()) {
                throw new IllegalArgumentException(
                        "Параметры задавайте в формате a=3; b=5"
                );
            }

            String name = pair[0].trim();
            if (name.equals(variable)) {
                throw new IllegalArgumentException(
                        "Имя параметра не должно совпадать с переменной интегрирования"
                );
            }
            if (parameters.containsKey(name)) {
                throw new IllegalArgumentException("Параметр " + name + " указан дважды");
            }

            double value = parseNumber(pair[1], "Параметр " + name);
            parameters.put(name, value);
        }
        return parameters;
    }

    private double parseNumber(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(fieldName + " не может быть пустым");
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + ": введите число");
        }
    }

    private int parseInteger(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(fieldName + " не может быть пустым");
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + ": введите целое число");
        }
    }
}