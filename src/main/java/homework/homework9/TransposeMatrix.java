package homework.homework9;

import java.util.Scanner;

public class TransposeMatrix {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Input first value: ");
        int M = scanner.nextInt();
        System.out.print("Input second value: ");
        int N = scanner.nextInt();
        int[][] matrix = new int [M][N];

        int[][] transposedMatrix = new int [N][M];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = (int) (Math.random() * 100);
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                transposedMatrix[j][i] = matrix[i][j];
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        for (int i = 0; i < transposedMatrix.length; i++) {
            for (int j = 0; j < transposedMatrix[i].length; j++) {
                System.out.print(transposedMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

}
