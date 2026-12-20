package homework.homework12;

public class DogMain {

    public static void main(String[] args) {

        Dog dog1 = new Dog("Sam", 3, 6.7, "Beagle");
        Dog dog2 = new Dog("Tom",1,3.2,"Maltipoo");

        System.out.println(dog1.equals(dog2));
        System.out.println(Dog.COUNT);
    }
}
