package com.sukanets.calc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    @ParameterizedTest
    @CsvSource({"2, 3, 5", "-4, 1.5, -2.5", "0, 0, 0"})
    void addWorks(double a, double b, double expected) throws Exception {
        assertEquals(expected, calc.add(a, b), 1e-9);
    }

    @Test
    void subtractAndMultiply() throws Exception {
        assertEquals(-7, calc.subtract(3, 10), 1e-9);
        assertEquals(12.5, calc.multiply(2.5, 5), 1e-9);
    }

    @Test
    void divideNormal() throws Exception {
        assertEquals(2.5, calc.divide(5, 2), 1e-9);
    }

    @Test
    void divideByZeroThrowsArithmetic() {
        ArithmeticException e = assertThrows(ArithmeticException.class, () -> calc.divide(9, 0));
        assertTrue(e.getMessage().contains("нуль"));
    }

    @Test
    void sqrtOfNegativeThrowsOwnException() {
        assertThrows(InvalidInputException.class, () -> calc.sqrt(-16));
    }

    @Test
    void sqrtNormal() throws Exception {
        assertEquals(4, calc.sqrt(16), 1e-9);
    }

    @Test
    void zeroInNegativePowerThrows() {
        assertThrows(InvalidInputException.class, () -> calc.power(0, -1));
    }

    @Test
    void nanIsRejected() {
        assertThrows(InvalidInputException.class, () -> calc.add(Double.NaN, 1));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "12x", "", "   ", "два"})
    void stringsInsteadOfNumbers(String input) {
        assertThrows(InvalidInputException.class, () -> NumberParser.parse(input));
    }

    @Test
    void parserAcceptsComma() throws Exception {
        assertEquals(2.5, NumberParser.parse("2,5"), 1e-9);
    }
}
