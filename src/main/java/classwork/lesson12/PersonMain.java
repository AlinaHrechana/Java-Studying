package classwork.lesson12;

public class PersonMain {

    public static void main(String[] args) {

        Person person1 = new Person("Alina", 23, 54.3, false);
        Person person2 = new Person("Ibragim", 55, 95.5, true);
        Person person3 = new Person("Alina", 23, 53.3, false);

        System.out.println(person1.equals(person2));
        System.out.println(person1.equals(person3));

        person3.setName("Lina");
        System.out.println(person3.getName());
        person3.incrementAge();

        System.out.println(person1.hashCode());
        System.out.println(person3.hashCode());
        System.out.println(person2.hashCode());
    }
}
