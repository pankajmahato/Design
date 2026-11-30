package com.pankajmahato.designpatterns.interpreter;

public class Runner {
    public static void main(String[] args) {
        Expression expression = new AddExpression(
                new NumberExpression(2),
                new MultiplyExpression(
                        new NumberExpression(3),
                        new NumberExpression(4)
                )
        );

        System.out.println("Result = " + expression.interpret());
    }
}
