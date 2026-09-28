package classwork.lesson5;

import java.util.Scanner;

public class ScannerTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("input the number: ");
        int number = scanner.nextInt();
        System.out.println("your number is: " + number);

        System.out.println("input the message: ");
        String message = scanner.next();
        System.out.println("your message is: " + message);
    }

}
