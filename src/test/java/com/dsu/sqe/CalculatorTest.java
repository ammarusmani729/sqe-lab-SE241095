package com.dsu.sqe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    @Test
    void addsPositiveNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void addsNegativeNumbers() {
        assertEquals(-5, calc.add(-2, -3));
    }

    @Test
    void subtractsPositiveNumbers() {
        assertEquals(3, calc.subtract(8, 5));
    }

    @Test
    void subtractsWithNegativeNumbers() {
        assertEquals(-5, calc.subtract(-2, 3));
    }

    @Test
    void multipliesPositiveNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void multipliesWithNegativeNumbers() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    void multiplyingByZeroGivesZero() {
        assertEquals(0, calc.multiply(0, 7));
    }

    @Test
    void dividesPositiveNumbers() {
        assertEquals(4, calc.divide(12, 3));
    }

    @Test
    void integerDivisionTruncatesTowardZero() {
        assertEquals(-2, calc.divide(-7, 3));
    }

    @Test
    void dividingByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }
}
