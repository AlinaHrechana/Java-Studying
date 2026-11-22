package classwork.lesson7;

import java.util.Scanner;

public class ArrayByUser {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Input array size: ");

        int arrayLength = scanner.nextInt();

        String[] strings = new String[arrayLength];

        for (int i = 0; i < strings.length; i++) {
            System.out.println("Input the number for element of strings[" + i + "]");
            strings[i] = scanner.next();
        }

        for (int i = 0; i < strings.length; i++) {
            System.out.println("strings[" + i + "] = " + strings[i]);
        }
    }

}
