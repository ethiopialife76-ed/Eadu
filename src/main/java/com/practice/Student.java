
package com.practice;

public class Student {

    private String name;
    private double mark;

    public Student(String name, double mark) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty"
            );
        }

        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(
                "Mark must be between 0 and 100"
            );
        }

        this.name = name;
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public double getMark() {
        return mark;
    }

    public String getGrade() {
        GradeCalculator calculator = new GradeCalculator();
        return calculator.calculateGrade(mark);
    }
}

