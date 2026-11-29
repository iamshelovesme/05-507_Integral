package ru.gr05507.domain;

import java.util.Map;

public class Calculation {
    private final FunctionDefinition functionDefinition;
    private final double lower;
    private final double upper;
    private final int intervals;
    private final IntegrationMethod method;
    private final double result;
    private final long elapsedNanoTime;

    public Calculation(FunctionDefinition functionDefinition,
                       double lower, double upper, int intervals,
                       IntegrationMethod method, double result, long elapsedNanoTime) {
        if (functionDefinition == null) {
            throw new IllegalArgumentException("Описание функции обязательно");
        }
        if (method == null) {
            throw new IllegalArgumentException("Метод обязателен");
        }
        this.functionDefinition = functionDefinition;
        this.lower = lower;
        this.upper = upper;
        this.intervals = intervals;
        this.method = method;
        this.result = result;
        this.elapsedNanoTime = elapsedNanoTime;
    }

    public String getFormula() { return functionDefinition.getFormula(); }
    public String getVariable() { return functionDefinition.getVariable(); }
    public Map<String, Double> getParameters() { return functionDefinition.getParameters(); }
    public FunctionDefinition getFunctionDefinition() { return functionDefinition; }
    public double getLower() { return lower; }
    public double getUpper() { return upper; }
    public int getIntervals() { return intervals; }
    public IntegrationMethod getMethod() { return method; }
    public double getResult() { return result; }
    public long getElapsedNanoTime() { return elapsedNanoTime; }
}