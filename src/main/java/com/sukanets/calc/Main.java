package com.sukanets.calc;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);
        System.out.println("Калькулятор. Операції: + - * / ^ sqrt. Для виходу введіть q");

        while (true) {
            System.out.print("\nОперація: ");
            if (!sc.hasNextLine()) {
                break;
            }
            String op = sc.nextLine().trim();
            if (op.equalsIgnoreCase("q")) {
                break;
            }
            try {
                double a = NumberParser.parse(ask(sc, "Перше число: "));
                double result;
                if (op.equals("sqrt")) {
                    System.out.println("\nОбчислюємо: sqrt(" + a + ")");
                    result = calc.sqrt(a);
                } else {
                    double b = NumberParser.parse(ask(sc, "Друге число: "));
                    System.out.println("\nОбчислюємо: " + a + " " + op + " " + b);
                    result = switch (op) {
                        case "+" -> calc.add(a, b);
                        case "-" -> calc.subtract(a, b);
                        case "*" -> calc.multiply(a, b);
                        case "/" -> calc.divide(a, b);
                        case "^" -> calc.power(a, b);
                        default -> throw new InvalidInputException("Невідома операція " + op);
                    };
                }
                System.out.println("Відповідь: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Арифметична помилка: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Помилка вводу: " + e.getMessage());
            } finally {
                System.out.println("-- запит оброблено --");
            }
        }
        System.out.println("Роботу завершено");
    }

    private static String ask(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.hasNextLine() ? sc.nextLine() : "";
    }
}
