package classwork.lesson11;

public class MethodTest {

    public static void main(String[] args) {

        int n = 10;

        System.out.println("number in main " + n);

        testPrimitive(n);

        System.out.println(n);
    }

    public static  void testPrimitive(int number) {

        System.out.println("number in method: " + number);

        number *= 2;

        System.out.println("number is method after modification " + number);
    }
}
