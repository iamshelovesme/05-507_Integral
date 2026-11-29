// ui/CalculationListPresenter.java
package ru.gr05507.ui;

import ru.gr05507.application.CalculationService;
import ru.gr05507.domain.Calculation;
import ru.gr05507.reports.DetailedReportCreator;
import ru.gr05507.reports.ReportCreator;
import ru.gr05507.reports.ShortReportCreator;

public class CalculationListPresenter {
    private final CalculatorView view;
    private final CalculationService service;

    public void showShortReport() {
        showReport(new ShortReportCreator());
    }

    public void showDetailedReport() {
        showReport(new DetailedReportCreator());
    }

    private void showReport(ReportCreator creator) {
        Calculation calculation = view.getSelected();
        if (calculation == null) {
            view.showError("Сначала выберите расчёт в списке");
            return;
        }
        view.showReport(creator.generate(calculation));
    }

    public CalculationListPresenter(CalculatorView view, CalculationService service) {
        this.view = view;
        this.service = service;
    }

    public void start() {
        refresh();
    }

    public void refresh() {
        view.showCalculations(service.getAll());
    }

    public void deleteSelected() {
        Calculation calculation = view.getSelected();
        if (calculation == null) {
            view.showError("Выберите расчёт в списке");
            return;
        }
        service.delete(calculation);
        refresh();
    }
}