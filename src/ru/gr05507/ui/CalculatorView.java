package ru.gr05507.ui;

import ru.gr05507.domain.Calculation;
import ru.gr05507.domain.IntegrationMethod;

import java.util.List;

public interface CalculatorView {
    String getFormula();
    String getVariableName();
    String getParametersText();
    String getLowerText();
    String getUpperText();
    String getIntervalsText();
    IntegrationMethod getMethod();
    Calculation getSelected();

    void clearForm();
    void showCalculations(List<Calculation> calculations);
    void showError(String message);
    void showReport(String report);
}