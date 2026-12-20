package homework.homework12;

public class HumanMain {

    public static void main(String[] args) {

        Human grandfather = new Human();
        Human grandmother = new Human();
        Human father = new Human("Sam", grandmother,grandfather);
        Human mother = new Human("Liza", grandmother, grandfather);
        Human child = new Human("John", mother, father);

        System.out.println(child);
        System.out.println(mother);
        System.out.println(father);
    }
}
