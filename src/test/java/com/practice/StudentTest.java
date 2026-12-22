
package com.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void shouldCreateStudent() {
        Student student = new Student("Abebe", 85);

        assertEquals("Abebe", student.getName());
        assertEquals(85, student.getMark());
    }

    @Test
    void shouldCalculateStudentGrade() {
        Student student = new Student("Hana", 95);

        assertEquals("A", student.getGrade());
    }

    @Test
    void shouldRejectEmptyStudentName() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Student("", 80)
        );
    }

    @Test
    void shouldRejectNullStudentName() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Student(null, 80)
        );
    }

    @Test
    void shouldRejectInvalidStudentMark() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Student("Abebe", 110)
        );
    }
}

