package homework.homework9;

public class NegativeNumbers {

    public static void main(String[] args) {

        int[][] matrix = new int[3][2];

        matrix[0][0] = -5;
        matrix[0][1] = 10;
        matrix[1][0] = -3;
        matrix[1][1] = -2;
        matrix[2][0] = 7;
        matrix[2][1] = 5;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < 0){
                    System.out.println("[" + i + "," + " " + j + "]");
                }
            }
        }
    }
}
