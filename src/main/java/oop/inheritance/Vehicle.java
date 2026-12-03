package oop.inheritance;

public class Vehicle {
    int currentSpeed;
    int maxSpeed;

    public Vehicle(int maxSpeed, int currentSpeed) {
        this.maxSpeed = maxSpeed;
        this.currentSpeed = currentSpeed;
    }

    void move(){
        System.out.println("is mowing...");
    }

}
