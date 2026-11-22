package classwork.lesson9;

public class Matrix {

    public static void main(String[] args) {

        int[][] coordinates = new int[2][3];

        coordinates[0][0] = 9;
        coordinates[0][1] = 5;
        coordinates[1][1] = 3;

        for (int i = 0; i < coordinates.length; i++) {
            for (int j = 0; j < coordinates[i].length; j++) {
                System.out.println(coordinates[i][j]);
            }

        }

    }
}
