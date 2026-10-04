package classwork.lesson6;

public class BombTimerDoWhile {

    public static void main(String[] args) {

        int timer = 10;
        do {
            System.out.println("Before bomb explode left " + timer + " sec");
            timer--;
        } while (timer > 0);
        System.out.println("Boom");

    }

}
