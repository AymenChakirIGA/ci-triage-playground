package com.citriage.playground.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @Test
    void shouldAddTwoNumbers() {
        assertEquals(7, calculatorService.add(3, 4));
    }

    @Test
    void shouldSubtractTwoNumbers() {
        assertEquals(5, calculatorService.subtract(9, 4));
    }

    @Test
    void shouldThrowWhenDividingByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.divide(10, 0));
    }
}
