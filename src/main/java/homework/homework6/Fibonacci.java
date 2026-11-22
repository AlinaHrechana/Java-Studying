package homework.homework6;

public class Fibonacci {

    public static void main(String[] args) {

        int firstMember = 1;
        int nextMember = 1;

        for (int i = 0; i < 12; i++) {
            int newMember = firstMember + nextMember ;
            firstMember = nextMember;
            nextMember = newMember ;
            System.out.println(newMember);
        }
    }
}
