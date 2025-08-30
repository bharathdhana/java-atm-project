package modules.essential;

class Bicycle {
    // Attributes
    protected String brand;
    protected String color;
    protected int speed;

    // Constructor
    public Bicycle(int speed, String brand, String color) {
        this.speed = speed;
        this.brand = brand;
        this.color = color;
    }

    // Behavior
    public void displayInfo() {
        System.out.println("Bicycle Brand: " + brand);
        System.out.println("Bicycle Color: " + color);
        System.out.println("Bicycle Speed: " + speed);
    }
}
class MountainBike extends Bicycle {
    // Additional attribute
    private final int seatHeight;

    // Constructor
    public MountainBike(int speed, String brand, String color, int seatHeight) {
        super(speed, brand, color);
        this.seatHeight = seatHeight;
    }

    // Overriding displayInfo method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mountain Bike Seat Height: " + seatHeight);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        MountainBike myMountainBike = new MountainBike(20, "Giant", "Blue", 30);
        myMountainBike.displayInfo();
    }
}
