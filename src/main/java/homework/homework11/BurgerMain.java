package homework.homework11;

public class BurgerMain {

    public static void main(String[] args) {

        Burger burger1 = new Burger(true, 1, true, true, true);
        Burger burger2 = new Burger(true, 1, true, true, false);
        Burger burger3 = new Burger(true, 2, true, true, true);

        System.out.println(burger1.equals(burger2));
        System.out.println(burger2.equals(burger3));
        System.out.println(burger1.equals(burger3));
    }
}