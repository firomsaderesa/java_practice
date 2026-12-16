
package edu.haramaya.cosc3053.day01;

import java.util.Scanner;

public class GradeCalc {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double mark = -1.0;

        // TODO 2.1: Input validation using do-while
        do {
            System.out.print("Enter exam mark [0.0 - 100.0]: ");

            if (scanner.hasNextDouble()) {
                mark = scanner.nextDouble();

                if (mark < 0.0 || mark > 100.0) {
                    System.out.println(
                            "❌ Invalid Score! Mark must be between 0.0 and 100.0."
                    );
                }

            } else {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.next();
                mark = -1.0;
            }

        } while (mark < 0.0 || mark > 100.0);


        // TODO 2.2: Calculate letter grade
        char letterGrade;

        if (mark >= 90) {
            letterGrade = 'A';
        } else if (mark >= 80) {
            letterGrade = 'B';
        } else if (mark >= 70) {
            letterGrade = 'C';
        } else if (mark >= 60) {
            letterGrade = 'D';
        } else {
            letterGrade = 'F';
        }


        // TODO 2.3: Modern switch expression
        String remark = switch (letterGrade) {
            case 'A' -> "Distinction! Outstanding academic performance.";
            case 'B' -> "Very Good! Excellent work.";
            case 'C' -> "Good! Keep improving.";
            case 'D' -> "Pass! You can do better.";
            case 'F' -> "Fail! More effort is required.";
            default -> "Unknown grade.";
        };


        // TODO 2.4: Output results
        String status = (mark >= 50) ? "PASSED" : "FAILED";

        System.out.println();
        System.out.println("-----------------------------------------");
        System.out.printf(" Exam Mark Score : %.2f / 100.00%n", mark);
        System.out.println(" Letter Grade    : " + letterGrade);
        System.out.println(" Academic Status : " + status);
        System.out.println(" Remark          : " + remark);
        System.out.println("-----------------------------------------");

        scanner.close();
    }
}
