package classwork.lesson5;

import java.util.Scanner;

public class IfTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("input the number: ");
        int number = scanner.nextInt();
        System.out.println("your number is: " + number);

        checkPositiveOrNo(number);
        checkNumberIsSeven(number);
        checkNumber(number);
    }

    public static void checkPositiveOrNo(int number) {
        if (number > 0) {
            System.out.println("your number > 0");
        }
        else {
            System.out.println("your number < 0");
        }
    }

    public static void checkNumberIsSeven(int number) {
        if (number == 7) {
            System.out.println("your number equals to 7");
        }
        else {
            System.out.println("your number != 7");
        }
    }

    public static void checkNumber(int number) {
        if (number == 0) {
            System.out.println("Number == " + 0);
        } else if (number > 0) {
            System.out.println("Number > 0");
        } else {
            System.out.println("Number < 0");
        }
    }
}
