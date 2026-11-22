package classwork.lesson9;

import java.util.Arrays;

public class TransMatrix {

    public static void main(String[] args) {

        int[][] matrix = new int [2][3];

        int[][] transMatrix = new int [3][2];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                transMatrix[j][i] = matrix [i][j];
            }
        }
    }

}
