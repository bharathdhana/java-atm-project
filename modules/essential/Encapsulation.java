package modules.essential;

public class Encapsulation {
    private String name;
    private int age;

    public Encapsulation(String name, int age) {
        this.age = age;
        this.name = name;
    }


    // Getter and Setter for Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for Age
    public int getAge() {
        return age;
    }

    public int setAge(int age) {
         return this.age = age;
    }


    public static void main(String[] args) {
        Encapsulation person = new Encapsulation("Alice", 25);
        System.out.println(person.getName());
        System.out.println(person); //Encapsulated msg
    }
}
