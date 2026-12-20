package homework.homework10;

public class PasswordGenerator {

    public static void main(String[] args) {

        String allowedCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_";
        String bigLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String smallLetters = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";

        int big = (int) (Math.random() * bigLetters.length());
        int small = (int) (Math.random() * smallLetters.length());
        int number = (int) (Math.random() * numbers.length());

        char bigSymbol = bigLetters.charAt(big);
        char smallSymbol = smallLetters.charAt(small);
        char numberSymbol = numbers.charAt(number);

        StringBuilder password = new StringBuilder();

        password = new StringBuilder("" + bigSymbol + smallSymbol + numberSymbol);

        for (int i = 0; i < 5; i++) {
            int random = (int) (Math.random() * allowedCharacters.length());
            char symbol = allowedCharacters.charAt(random);

            password.append(symbol);
        }
        System.out.println(password);
    }
}
