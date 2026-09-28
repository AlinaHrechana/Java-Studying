package classwork.lesson5;

import java.util.Scanner;

public class SwitchTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int monthNumber = scanner.nextInt();

        switch (monthNumber) {
            case 1:
                System.out.println("January");
                break;
            case 2:
                System.out.println("February");
                break;
            default:
                System.out.println("Other month!");
        }

    }

}
