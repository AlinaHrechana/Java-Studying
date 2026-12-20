package homework.homework11;

import java.util.Objects;

public class Burger {

    boolean bun;
    int meat;
    boolean cheese;
    boolean greens;
    boolean mayonnaise;

    public Burger(){

    }

    public Burger(boolean bun, int meat, boolean cheese, boolean greens, boolean mayonnaise){

        this.bun = bun;
        this.meat = meat;
        this.cheese = cheese;
        this.greens = greens;
        this.mayonnaise = mayonnaise;
        System.out.println(this);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Burger burger = (Burger) o;
        return bun == burger.bun && meat == burger.meat && cheese == burger.cheese && greens == burger.greens && mayonnaise == burger.mayonnaise;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bun, meat, cheese, greens, mayonnaise);
    }

    @Override
    public String toString() {
        return "Burger{" +
                "bun=" + bun +
                ", meat=" + meat +
                ", cheese=" + cheese +
                ", greens=" + greens +
                ", mayonnaise=" + mayonnaise +
                '}';
    }
}
