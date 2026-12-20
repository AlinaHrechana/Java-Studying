package classwork.lesson11;

public class DogComparator {

    public static void main(String[] args) {

        Dog dog1 = new Dog();
        Dog dog2 = dog1;

        if (dog1 == dog2) {
            System.out.println("Links are equal");
        }

        if (dog1.equals(dog2)) {
            System.out.println("Values are equal");
        }
    }
}
