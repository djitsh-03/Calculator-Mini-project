package com.example.calculator;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Calculator1 {

    private static int getPrecedence(String token) {
        return switch (token) {
            case "(", ")" -> 4;
            case "^" -> 3;
            case "x", "/" -> 2;
            case "+", "-" -> 1;
            default -> -1;
        };
    }

    private static boolean leftAssociative(String token) {
        return token.matches("[+\\-x/]");
    }

    private static boolean rightAssociative(String token) {
        return token.matches("[\\^]");
    }


    private static boolean isOperator(String token) {
        return token.matches("[+\\-x/^()]");
    }

    private static boolean isNumber(String token) {
        return  (token.matches("[-]?\\d*\\.\\d+")
                || token.matches("[-]?\\d+"));
    }

    private static int compare(String op1, String op2) {
        if (!(isOperator(op1) || isOperator(op2)))
            throw new IllegalArgumentException("Argument not operator");
        return getPrecedence(op1) - getPrecedence(op2);
    }

    private static String toRPN(String expression) {
        String[] tokens = expression.split("\\s+");
        Stack<String> opStack = new Stack<>();
        Queue<String> outQueue = new LinkedList<>();

        for (String token : tokens) {
            if (isNumber(token)) {
                outQueue.add(token);
            } else if (isOperator(token)) {
                if (token.equals("(")) {
                    opStack.push(token);
                } else if (rightAssociative(token)) {
                    opStack.push(token);
                } else if (token.equals(")")) {
                    while (!opStack.isEmpty()
                            && !opStack.peek().equals("("))
                        outQueue.add(opStack.pop());
                    opStack.pop(); // Eject the open parenthesis
                }  else {
                    while (!opStack.isEmpty()
                            && leftAssociative(token)
                            && !opStack.peek().matches("[()]")
                            && compare(opStack.peek(), token) >= 0
                    ) {
                        outQueue.add(opStack.pop());
                    }
                    opStack.push(token);
                }
            }
        }
        while (!opStack.isEmpty()) {
            outQueue.add(opStack.pop());
        }

        StringBuilder builder = new StringBuilder();
        while (!outQueue.isEmpty()) {
            builder.append(outQueue.remove());
            builder.append(" ");
        }
        return builder.toString();
    }

    public static double evaluate (String expr) throws IllegalArgumentException{
        String rpn = toRPN(expr);
        String[] tokens = rpn.split("\\s+");
        Stack<String> vals = new Stack<>();
//        System.out.println(tokens);
//        System.out.println(vals.isEmpty());
        double result = 0;

        try {
            for (String token : tokens)
                if (isNumber(token)) {
                    vals.push(token);
                } else if (isOperator(token)) {
                    double b = Double.parseDouble(vals.pop());
                    double a = Double.parseDouble(vals.pop());
                    result = switch (token) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "x" -> a * b;
                        case "/" -> a / b;
                        case "^" -> Math.pow(a, b);
                        default -> result;
                    };
                    vals.push(String.valueOf(result));
                }

            return Double.parseDouble(vals.pop());
        } catch (Exception e) {
            throw new IllegalArgumentException("Syntax Error!");
        }
    }
}

