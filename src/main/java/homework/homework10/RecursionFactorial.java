package homework.homework10;

import java.util.Scanner;

public class RecursionFactorial {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число, факториал которого вам необходимо вычислить: ");
        int number = scanner.nextInt();

        if (number < 0 || number > 15) {
            System.out.println("Введите число не меньше 0 и не больше 15!");
            System.exit(0);
        }
        System.out.println("Факториал указаного числа: " + factorialCalculation(number));
    }

    public static int factorialCalculation(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorialCalculation(n - 1);
    }
}

