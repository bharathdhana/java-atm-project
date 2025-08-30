package modules.essential;

public abstract class Abstraction {
   // Abstract class for displaying user information
    void display() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
    }
    //abstract methods
    abstract String getName();

    abstract int getAge();

    public static void main(String[] args) {
        Abstraction obj = new Abstraction() {
            // Anonymous class implementation
            @Override
            String getName() { return "John Doe"; }

            @Override
            int getAge() { return 30; }
        };
        // Display user information
        obj.display();
    }

}
