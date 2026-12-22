
package com.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator =
            new GradeCalculator();

    @Test
    void shouldReturnGradeA() {
        assertEquals("A", calculator.calculateGrade(95));
    }

    @Test
    void shouldReturnGradeB() {
        assertEquals("B", calculator.calculateGrade(85));
    }

    @Test
    void shouldReturnGradeC() {
        assertEquals("C", calculator.calculateGrade(75));
    }

    @Test
    void shouldReturnGradeD() {
        assertEquals("D", calculator.calculateGrade(65));
    }

    @Test
    void shouldReturnGradeF() {
        assertEquals("F", calculator.calculateGrade(40));
    }

    @Test
    void shouldAcceptMaximumMark() {
        assertEquals("A", calculator.calculateGrade(100));
    }

    @Test
    void shouldAcceptMinimumMark() {
        assertEquals("F", calculator.calculateGrade(0));
    }

    @Test
    void shouldRejectNegativeMark() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateGrade(-5)
        );
    }

    @Test
    void shouldRejectMarkAbove100() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateGrade(105)
        );
    }

    @Test
    void shouldIdentifyPassingStudent() {
        assertTrue(calculator.isPass(75));
    }

    @Test
    void shouldIdentifyFailingStudent() {
        assertFalse(calculator.isPass(45));
    }
}
