package classwork.lesson7;

import java.util.Scanner;

public class ArrayForTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numbersLength = scanner.nextInt();

        int[] numbers = new int[numbersLength];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i * 2;
        }

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0)
            System.out.print(numbers[i] + ", ");
        }
    }
}
