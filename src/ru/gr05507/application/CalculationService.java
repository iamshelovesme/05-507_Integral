package ru.gr05507.application;

import ru.gr05507.domain.Calculation;
import ru.gr05507.domain.CalculationRepository;
import ru.gr05507.domain.FormulaParser;
import ru.gr05507.domain.FunctionDefinition;
import ru.gr05507.domain.IntegrationMethod;
import ru.gr05507.domain.Integrator;

import java.util.List;
import java.util.function.DoubleUnaryOperator;

public class CalculationService {
    private final CalculationRepository repository;
    private final FormulaParser parser;

    public CalculationService(CalculationRepository repository, FormulaParser parser) {
        this.repository = repository;
        this.parser = parser;
    }

    public Calculation calculate(FunctionDefinition definition,
                                 double lower, double upper,
                                 int intervals, IntegrationMethod method) {
        DoubleUnaryOperator function = parser.parse(definition);

        long startTime = System.nanoTime();
        double result = Integrator.integrate(function, lower, upper, intervals, method);
        long elapsedNanoTime = System.nanoTime() - startTime;

        Calculation calculation = new Calculation(
                definition, lower, upper, intervals, method, result, elapsedNanoTime
        );
        repository.save(calculation);
        return calculation;
    }

    public Calculation calculate(String formula, double lower, double upper,
                                 int intervals, IntegrationMethod method) {
        FunctionDefinition definition = FunctionDefinition.builder(formula).build();
        return calculate(definition, lower, upper, intervals, method);
    }

    public void delete(Calculation calculation) {
        repository.delete(calculation);
    }

    public List<Calculation> getAll() {
        return repository.findAll();
    }
}