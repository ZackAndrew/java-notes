package basics;

import java.util.Optional;

public class StaticVariables {
    public static void main(String[] args) {
        Car toyota = new Car();
        toyota.currentSpeed = 150;
        toyota.maxSpeed = 220;
        toyota.wheels = 2;

        Car bmw = new Car();
        bmw.currentSpeed = 150;
        bmw.maxSpeed = 300;
        Car.wheels = 4;

        String[][] people = {
                {"Mr", "Ms"},
                {"Smith", "Rachel", "Jackson"},
                {"Anna", "JOhn","deer", "223"},
                {}
        };
            for (int lineIndex = 0; lineIndex < people.length; lineIndex++) {
                for (int rowIndex = 0; rowIndex < people[lineIndex].length; rowIndex++) {
                    System.out.println(people[lineIndex][rowIndex]);
                }
            }

            int d = 512;
            byte f = (byte) d;
        System.out.println(f);

        String textblock1 = """
                   This is a Java text block
                   """;

        String textblock2 = """
                   This is a Java text block
                   """;

        String textblock3 = """
                   This is a Java text block
               """;

        System.out.println(textblock1);
        System.out.println(textblock2);
        System.out.println(textblock3);
        System.out.println(textblock1==textblock2);
    }
}
class Animal {}
class Dog extends Animal {
    public void bark() {}
}

class Car{
    int currentSpeed;
    int maxSpeed;
    static int wheels = 4;
    char i;

    @Override
    public String toString() {
        return "Car{" +
                "currentSpeed=" + currentSpeed +
                ", maxSpeed=" + maxSpeed +
                ", wheels=" + wheels +'}';
    }


    void count(){
        while(i<10){
            System.out.println(i);
            i++;
        }
    }
}
