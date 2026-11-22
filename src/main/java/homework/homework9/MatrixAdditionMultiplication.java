package homework.homework9;

public class MatrixAdditionMultiplication {

    public static void main(String[] args) {

        int[][] matrix1 = new int[3][3];
        int[][] matrix2 = new int[3][3];
        int[][] sumMatrix = new int[3][3];
        int[][] multiplyMatrix = new int[3][3];

        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                matrix1[i][j] = (int) (Math.random() * 100);
                matrix2[i][j] = (int) (Math.random() * 100);
            }
        }

        System.out.print("First and second matrix: \n");
        printMatrix(matrix1);
        printMatrix(matrix2);

        System.out.println("Sum:");
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                sumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(sumMatrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("\n");

        System.out.println("Multiplication:");
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                multiplyMatrix[i][j] = matrix1[i][j] * matrix2[j][i];
                System.out.print(multiplyMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printMatrix (int[][] matrix) {
        for (int[] ints : matrix) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }
        System.out.print("\n");
    }
}