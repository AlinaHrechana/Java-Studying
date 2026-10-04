package classwork.lesson6;

import java.util.Scanner;

public class PrintNumbers {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String input;

        while (!(input = scanner.nextLine()).equals("Stop")) {

            System.out.println("Your input is: " + input);

        }

    }

}
