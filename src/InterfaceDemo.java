interface Motor {
    int capacity = 1000;   // public static final by default

    void run();
    void consume();
}

class WashingMachine implements Motor {

    @Override
    public void run() {
        System.out.println("Motor is running");
    }

    @Override
    public void consume() {
        System.out.println("Motor is consuming power");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();

        System.out.println("Capacity of the motor is " + wm.capacity);
    }
}
