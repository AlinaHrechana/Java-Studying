package homework.homework7;

import java.util.Scanner;

public class IncreasingSequence {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in) ;
        int numbersLength = scanner.nextInt();

        int[] numbers = new int[numbersLength] ;
        boolean increase = true;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }

        for (int i = 1; i < numbers.length; i++) {
            if (!(numbers[i] > numbers[i - 1])) {
                System.out.print("Array is not increasing-type");
                increase = false;
                break;
            }
        }
    }
}