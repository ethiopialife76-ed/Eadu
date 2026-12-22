
package com.practice;

public class GradeCalculator {

    public String calculateGrade(double mark) {

        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(
                "Mark must be between 0 and 100"
            );
        }

        if (mark >= 90) {
            return "A";
        } else if (mark >= 80) {
            return "B";
        } else if (mark >= 70) {
            return "C";
        } else if (mark >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public boolean isPass(double mark) {
        return calculateGrade(mark).equals("A")
                || calculateGrade(mark).equals("B")
                || calculateGrade(mark).equals("C")
                || calculateGrade(mark).equals("D");
    }
}
