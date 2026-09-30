package homework.homework5;

import java.util.Scanner;

public class CarryOnBaggage {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Input the height of your carry-on luggage: ");
        int height = scanner.nextInt();

        System.out.println("Input the width of your carry-on luggage: ");
        int width = scanner.nextInt();

        System.out.println("Input the length of your carry-on luggage: ");
        int length = scanner.nextInt();

        checkBaggageSize(height, width, length);
    }

    public static void checkBaggageSize(int height, int width, int length) {

        if ((height <= 40 && width <= 20 && length <= 55 ) ||
           (height <= 53 && width <= 22 && length <= 40 )) {
            System.out.println("The dimensions are acceptable for carry-on baggage.");
        } else {
            System.out.println("The dimensions are not acceptable for carry-on baggage.");
        }
    }
}
