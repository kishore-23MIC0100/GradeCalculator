package main;
import java.util.Scanner;
public class GradeCalculator1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.printf("Grade Calculator");
        Scanner scanner = new Scanner(System.in);
        int[] marks = new int[5];
        int total = 0;

        System.out.println("--- Student Grade Calculator ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
            total += marks[i];
        }
        double average = total / 5.0;
        char grade;

        if (average >= 90) grade = 'A';
        else if (average >= 80) grade = 'B';
        else if (average >= 70) grade = 'C';
        else if (average >= 60) grade = 'D';
        else grade = 'F';

        System.out.println("\n--- Results ---");
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Percentage: %.2f%%\n", average);
        System.out.println("Grade: " + grade);

        scanner.close();
	}

}
