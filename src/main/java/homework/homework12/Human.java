package homework.homework12;

public class Human {

    private String name;
    private Human mother;
    private Human father;

    public Human(){

    }

    public Human(String name, Human mother, Human father){

        this.name = name;
        this.mother = mother;
        this.father = father;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Human getMother() {
        return mother;
    }

    public void setMother(Human mother) {
        this.mother = mother;
    }

    public Human getFather() {
        return father;
    }

    public void setFather(Human father) {
        this.father = father;
    }

    @Override
    public String toString() {
        return "Human{" +
                "name='" + name + '\'' +
                ", mother=" + mother +
                ", father=" + father +
                '}';
    }
}
