package classwork.lesson11;

public class StringBuilderTest {

    public static void main(String[] args) {

        String string = "Test";

        System.out.println(string + "1" + "2");

        StringBuilder stringBuilder = new StringBuilder(string);
        stringBuilder
                .append("1")
                .append("2");
        System.out.println(stringBuilder);

        String string1 =  stringBuilder.toString();

    }

}
