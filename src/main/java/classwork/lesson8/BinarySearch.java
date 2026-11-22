package classwork.lesson8;

import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {

        int[] numbers = {7, 4, 8, 55, 21, 5, 99, 3, 1, 31};
        Arrays.sort(numbers);
        System.out.print(Arrays.toString(numbers));

        int key = 8;
        int low = 0;
        int high = numbers.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (numbers[mid] < key) {
                low = mid + 1;
            } else if (numbers[mid] > key) {
                high = mid - 1;
            } else {
                System.out.print("\n" + mid);
                break;
            }
        }
    }
}
