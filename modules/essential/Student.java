package modules.essential;
public class Student {
    private String name;
    private int age;
    private String department;

    //constructor
    public Student(String name, int age, String department) {
       //this keyword for passing
        this.name = name;
        this.age = age;
        this.department = department;
    }

    //default constructor
    public Student() {}

    // Getters and Setters
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDepartment() {
        return department;
    }    
    

    // Override toString method
    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", department=" + department + "]";
    }
    
    public static void main(String[] args) {
        // Class Object = new keyword Constructor()
        Student student1 = new Student("Alice", 20, "Computer Science");
        System.out.println(student1);
        System.out.println(student1.getName());
        System.out.println(student1.getAge());
        System.out.println(student1.getDepartment());
    }
}