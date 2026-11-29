package ru.gr05507.infrastructure;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import ru.gr05507.domain.FormulaParser;
import ru.gr05507.domain.FunctionDefinition;

import java.util.Map;
import java.util.function.DoubleUnaryOperator;

public class Exp4jFormulaParser implements FormulaParser {
    @Override
    public DoubleUnaryOperator parse(FunctionDefinition definition) {
        Expression expression = buildExpression(definition);
        return value -> evaluateAt(expression, definition.getVariable(), value);
    }

    private Expression buildExpression(FunctionDefinition definition) {
        try {
            ExpressionBuilder builder = new ExpressionBuilder(definition.getFormula());
            builder.variable(definition.getVariable());

            if (!definition.getParameters().isEmpty()) {
                builder.variables(definition.getParameters().keySet());
            }

            Expression expression = builder.build();
            for (Map.Entry<String, Double> parameter : definition.getParameters().entrySet()) {
                expression.setVariable(parameter.getKey(), parameter.getValue());
            }
            return expression;
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException(
                    "Не удалось разобрать формулу: " + ex.getMessage(), ex
            );
        }
    }

    private double evaluateAt(Expression expression, String variable, double value) {
        try {
            return expression.setVariable(variable, value).evaluate();
        } catch (RuntimeException ex) {
            throw new IllegalArgumentException(
                    "Не удалось вычислить формулу при " + variable + " = " + value, ex
            );
        }
    }
}