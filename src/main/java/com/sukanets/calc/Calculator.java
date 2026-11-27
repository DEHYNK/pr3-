package com.sukanets.calc;

public class Calculator {

    public double add(double a, double b) throws InvalidInputException {
        check(a, b);
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        check(a, b);
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        check(a, b);
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        check(a, b);
        if (b == 0) {
            throw new ArithmeticException("Ділити на нуль не можна");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        check(a, 0);
        if (a < 0) {
            throw new InvalidInputException("Корінь з від'ємного числа " + a + " не рахується");
        }
        return Math.sqrt(a);
    }

    public double power(double a, double b) throws InvalidInputException {
        check(a, b);
        if (a == 0 && b < 0) {
            throw new InvalidInputException("0 у від'ємному степені не визначено");
        }
        return Math.pow(a, b);
    }

    // NaN та нескінченність теж вважаємо поганими вхідними даними
    private void check(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Число має бути скінченим");
        }
    }
}
