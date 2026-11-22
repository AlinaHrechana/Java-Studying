package homework.homework6;

import java.util.Scanner;

public class GuessTheNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Guess the generated number!");

        int random = (int) (Math.random() * 10);
        int number = scanner.nextInt();

        while (number != random) {
            number = scanner.nextInt();
        }
        System.out.println("You guessed the generated number!");

    }
}