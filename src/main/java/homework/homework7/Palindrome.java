package homework.homework7;

public class Palindrome {

    public static void main(String[] args) {

        String string = "ABCCBA";

        for (int i = 0; i < string.length()/2; ++i) {
            if (string.charAt(i) != string.charAt(string.length()-1-i)) {
                System.out.println("String is not palindrome");
                break;
            }

        }
    }

}
