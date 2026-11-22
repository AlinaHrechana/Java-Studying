package homework.homework7;

import java.util.Scanner;

public class CopyArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] bigArray = new int[20];
        int[] smallArray1 = new int[10];
        int[] smallArray2 = new int[10];

        for (int i = 0; i < 20; i++) {
            bigArray[i] = scanner.nextInt(); }

        for (int i = 0; i < 10; i++) {
            smallArray1[i] = bigArray[i];
            System.out.print(smallArray1[i] + " "); }

        System.out.println(" ");

        for (int i = 0; i < 10; i++) {
            smallArray2[i] = bigArray[i+10];
            System.out.print(smallArray2[i] + " "); }
    }
    }
