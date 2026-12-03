package oop.inheritance;

public class Car extends Vehicle{
    int numOfDoors;

    public Car(int maxSpeed, int currentSpeed) {
        super(maxSpeed, currentSpeed);
    }

    @Override
    void move() {
        System.out.println("is mowing fast...");;
    }
    void closeDoor(){
        System.out.println("close door...");
    }
}
