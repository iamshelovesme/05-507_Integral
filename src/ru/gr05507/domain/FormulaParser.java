package ru.gr05507.domain;

import java.util.function.DoubleUnaryOperator;

public interface FormulaParser {
    DoubleUnaryOperator parse(FunctionDefinition definition);

    default DoubleUnaryOperator parse(String formula) {
        FunctionDefinition definition = FunctionDefinition.builder(formula).build();
        return parse(definition);
    }
}