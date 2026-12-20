package classwork.lesson12;

import java.util.Objects;

public class Person {

    private String name;
    private int age;
    private double weight;
    private boolean isLonely;

    public Person(String name, int age, double weight, boolean isLonely) {

        this.name = name;
        this.age = age;
        this.weight = weight;
        this.isLonely = isLonely;
    }

    void incrementAge(){
        this.age += 1;
        System.out.println(this.age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", isLonely=" + isLonely +
                '}';
    }
}
