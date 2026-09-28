package homework.homework5;

import java.util.Scanner;

public class ScholarshipCalculation {

    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);

        System.out.println("Input your mark 1 : ");
        int mark1 = scanner.nextInt();
        checkMarkGap(mark1);

        System.out.println("Input your mark 2 : ");
        int mark2 = scanner.nextInt();
        checkMarkGap(mark2);

        System.out.println("Input your mark 3 : ");
        int mark3 = scanner.nextInt();
        checkMarkGap(mark3);

        System.out.println("Input your mark 4 : ");
        int mark4 = scanner.nextInt();
        checkMarkGap(mark4);

        System.out.println("Input your mark 5 : ");
        int mark5 = scanner.nextInt();
        checkMarkGap(mark5);

        int averageMark = (mark1 + mark2 + mark3 + mark4 + mark5) / 5;

        System.out.println("Your average mark: " + averageMark);

        if (averageMark >= 10) {
            System.out.println("You are eligible to receive an increased scholarship.");
        } else if (averageMark >= 8) {
            System.out.println("You are eligible to receive a standard scholarship.");
        } else {
            System.out.println("You are not eligible to receive a scholarship.");
        }
    }

    public static void checkMarkGap (int mark) {
        if (mark < 0 || mark > 12) {
            System.out.println("Illegal argument");
            System.exit(-1);
        }
    }
}