package homework.homework8;

import java.util.Arrays;

public class ZerosFirst {

    public static void main(String[] args) {

        int [] numbers = {5, 3, 0, 13, 0, 4, 0 };
        int zero = 0;
        int temp;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == 0 ){
                temp = numbers[zero];
                numbers[zero] = numbers[i];
                numbers[i] = temp;
                zero++;

            }
        }
        System.out.println(Arrays.toString(numbers));
    }
}
