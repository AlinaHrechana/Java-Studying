package classwork.lesson13;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class PetStore {

    public static void main(String[] args) throws IOException {

        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Animal("Unknown"));
        animals.add(new Cat("Chloe"));
        animals.add(new Dog("Chapik"));
        animals.add(new Parrot("Kesha"));

        String input;
        System.out.println("Available options: cat, dog, parrot, exit");
        while (!(input = bufferedReader.readLine()).equals("exit")){

            String name;
            Animal animal;

            switch (input){
                case "cat":
                    System.out.println("Input cat name: ");
                    name = bufferedReader.readLine();
                    animal = new Cat(name);
                    animals.add(animal);
                    System.out.println("Available options: cat, dog, parrot, exit");
                    break;
                case "dog":
                    System.out.println("Input dog name: ");
                    name = bufferedReader.readLine();
                    animal = new Dog(name);
                    animals.add(animal);
                    System.out.println("Available options: cat, dog, parrot, exit");
                    break;
                case "parrot":
                    System.out.println("Input parrot name: ");
                    name = bufferedReader.readLine();
                    animal = new Parrot(name);
                    animals.add(animal);
                    System.out.println("Available options: cat, dog, parrot, exit");
                    break;
                default:
                    System.out.println("Unknown type of animal.");
            }
        }

        for (Animal animal : animals) {
            animal.speak();
        }
    }
}
