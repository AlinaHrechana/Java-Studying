package classwork.lesson6;

public class BombTimer {

    public static void main(String[] args) {

        for (int i = 10; i > 0; i--) {
            printBombMessage(i);
        }
        System.out.println("Boom");
    }

    public static void printBombMessage(int number) {
        System.out.println("Before bomb explode left " + number + " sec");
    }

}

