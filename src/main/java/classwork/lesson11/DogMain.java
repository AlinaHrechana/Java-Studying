package classwork.lesson11;

public class DogMain {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.name = "Chapik ";
        dog.age = 3;

        dog.run();

        System.out.println(dog.name);
        System.out.println(dog.age);

        Dog dog3 = new Dog("Tomas");
        System.out.println(dog3.name);

    }
}
