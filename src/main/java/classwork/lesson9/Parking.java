package classwork.lesson9;

public class Parking {

    public static void main(String[] args) {

        boolean[][][] parking = {
                {
                        {true, false, true},
                        {true, false, true},
                        {true, false, true},
                },
                {
                        {true, false, true},
                        {true, false, true},
                        {true, false, true},
                },
                {
                        {true, false, true},
                        {true, false, true},
                        {true, false, true},
                },
        };
        for (int i = 0; i < parking.length; i++) {

            System.out.println("Level " + i);

            for (int j = 0; j < parking[i].length; j++) {

                for (int k = 0; k < parking[i][j].length; k++) {

                    System.out.print(parking[i][j][k] + " ");

                }

                System.out.println();

            }
        }

    }
}
