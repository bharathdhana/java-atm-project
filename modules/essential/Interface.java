package modules.essential;

interface Bike{
    // declare methods, cant define methods
    void ride();
    void stop();
}

public class Interface implements Bike {
    // Implementing the methods from the Bike interface
    @Override
    public void ride() {
        System.out.println("Riding the bike");
    }

    @Override
    public void stop() {
        System.out.println("Stopping the bike");
    }

    public static void main(String[] args) {
        Interface bike = new Interface();
        bike.ride();
        bike.stop();
    }
}

