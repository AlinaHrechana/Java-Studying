package homework.homework8;

import java.util.Arrays;
import java.util.Scanner;

public class Lottery {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] lotteryNumbers = new int[7];
        int[] playerNumbers = new int[7];

        for (int i = 0; i <lotteryNumbers.length ; i++) {
           int random = ((int) (Math.random()*10));
           lotteryNumbers[i] = random;
        }
        System.out.println("Guess the numbers! ");
        for (int i = 0; i <playerNumbers.length ; i++) {
           playerNumbers[i] = scanner.nextInt();
        }
        
        Arrays.sort(lotteryNumbers);
        Arrays.sort(playerNumbers);

        System.out.println ("Lottery numbers " + (Arrays.toString(lotteryNumbers) + "\n" + "Player numbers " + (Arrays.toString(playerNumbers))));

        int count = 0;
        int length = 7;
        for (int i = 0; i <length; i++) {
            if (lotteryNumbers[i] == playerNumbers[i]){
                count++;
            }
        }
        System.out.println("You guessed " + count + " numbers!");
    }
}
