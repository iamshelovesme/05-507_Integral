package ru.gr05507.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class FunctionDefinition {
    private final String formula;
    private final String variable;
    private final Map<String, Double> parameters;

    private FunctionDefinition(Builder builder) {
        if (builder.formula == null || builder.formula.isBlank()) {
            throw new IllegalArgumentException("Формула не может быть пустой");
        }
        if (builder.variable == null || builder.variable.isBlank()) {
            throw new IllegalArgumentException("Имя переменной не может быть пустым");
        }
        String normalizedVariable = builder.variable.trim();
        if (builder.parameters.containsKey(normalizedVariable)) {
            throw new IllegalArgumentException(
                    "Переменная интегрирования не может одновременно быть параметром"
            );
        }

        this.formula = builder.formula.trim();
        this.variable = normalizedVariable;
        this.parameters = Collections.unmodifiableMap(
                new LinkedHashMap<>(builder.parameters)
        );
    }

    public String getFormula() {
        return formula;
    }

    public String getVariable() {
        return variable;
    }

    public Map<String, Double> getParameters() {
        return parameters;
    }

    public static Builder builder(String formula) {
        return new Builder(formula);
    }

    public static class Builder {
        private final String formula;
        private String variable = "x";
        private final Map<String, Double> parameters = new LinkedHashMap<>();

        private Builder(String formula) {
            this.formula = formula;
        }

        public Builder variable(String variable) {
            this.variable = variable == null ? null : variable.trim();
            return this;
        }

        public Builder parameter(String name, double value) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Имя параметра не может быть пустым");
            }
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Значение параметра должно быть конечным числом");
            }
            parameters.put(name.trim(), value);
            return this;
        }

        public FunctionDefinition build() {
            return new FunctionDefinition(this);
        }
    }
}