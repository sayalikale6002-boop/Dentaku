package com.chatura.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void testAddition() {

        assertEquals(15, calc.add(10, 5));
    }

    @Test
    void testSubtraction() {

        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void testMultiplication() {

        assertEquals(50, calc.multiply(10, 5));
    }

    @Test
    void testDivision() {

        assertEquals(2.0, calc.divide(10, 5), 0.0001);
    }

    @Test
    void testModulus() {

        assertEquals(1, calc.modulus(10, 3));
    }

    @Test
    void testDivisionByZero() {

        assertThrows(
            ArithmeticException.class,
            () -> calc.divide(10, 0)
        );
    }

    @Test
    void testModulusByZero() {

        assertThrows(
            ArithmeticException.class,
            () -> calc.modulus(10, 0)
        );
    }
}