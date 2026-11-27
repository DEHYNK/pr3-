package com.sukanets.calc;

public final class NumberParser {

    private NumberParser() {
    }

    // приймає і кому і крапку як роздільник, 2,5 = 2.5
    public static double parse(String text) throws InvalidInputException {
        if (text == null || text.isBlank()) {
            throw new InvalidInputException("Порожнє значення замість числа");
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidInputException("\"" + text.trim() + "\" не є числом");
        }
    }
}
