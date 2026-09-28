package classwork.lesson5;

import java.util.Scanner;

public class MoneyGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Input your points: ");
        int points = scanner.nextInt();

        if (points >= 1000) {
            System.out.println("You won 50 000$!");
        } else if (points >= 500) {
            System.out.println("You won 20 000$!");
        } else if (points >= 100) {
            System.out.println("You won 10 000$!");
        } else {
            System.out.println("Not enough points!");
        }

    }

}
