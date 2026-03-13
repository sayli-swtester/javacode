package module2programs;

interface Vehicle {
    void start();
    void stop();
}
abstract class Car implements Vehicle {
    abstract void horn();

    void fuelcheck() {
        System.out.println("this is concrete method of class");
    }

    @Override
    public void start() {
        System.out.println("this is first abstract method of interface");
    }
    @Override
    public void stop() {
        System.out.println("this is second abstract method of interface");
    }
}
class Bike extends Car {
    @Override
    void horn() {
        System.out.println("this is the abstract method of class");
    }
}


