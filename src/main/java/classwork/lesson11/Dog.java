package classwork.lesson11;

import java.util.Objects;

public class Dog {

    public Dog() {
        System.out.println("dog is created");
    }

    public Dog(String name) {
        this.name = name;
    }

    public String name;
    public int age;

    public void run() {
        System.out.println(this.name + "runs");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dog dog = (Dog) o;
        return age == dog.age && Objects.equals(name, dog.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
