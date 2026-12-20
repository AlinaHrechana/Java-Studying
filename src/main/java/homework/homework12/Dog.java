package homework.homework12;

import java.util.Objects;

public class Dog {

    public static int COUNT;

    String name;
    int age;
    double weight;
    String breed;

    public Dog(String name, int age, double weight, String breed){

        this.name = name;
        this.age = age;
        this.weight = weight;
        this.breed = breed;
        COUNT++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Dog dog)) return false;
        return age == dog.age && Double.compare(weight, dog.weight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, weight);
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", breed='" + breed + '\'' +
                '}';
    }
}
