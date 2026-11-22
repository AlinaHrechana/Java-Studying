package classwork.lesson7;

public class ArrayTest {

    public static void main(String[] args) {

        int[] numbers = new int[10];
        System.out.println(numbers);

        numbers[1] = 33;
        System.out.println(numbers[0] + ", " + numbers[1]);

        String[] strings = new String[5];
        strings[0] = "Hello";
        System.out.println("strings[0]: " + strings[0]);
        System.out.println(strings[1]);

        String[] strings2 = strings; //равняем ссылку на объект
        System.out.println("strings2[0]" + strings2[0]);

        strings2[0] = "Brand new string";
        System.out.println("strings[0] = " + strings[0]);
        System.out.println("strings2[0] = " + strings2[0]);

        System.out.println(strings);
        System.out.println(strings2);
    }

}
