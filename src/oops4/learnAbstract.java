package oops4;

public class learnAbstract {
    public static void main(String[] args) {
//        Vehicle v1 = new Vehicle();
        Car c1 = new Car();
        c1.brakes(4);
        c1.accelerate();
        c1.honks();
    }



}

abstract class Vehicle{

    abstract void accelerate();
    abstract int  brakes(int wheels);

    void honks(){
        System.out.println("vehicle honks");
    }
}
class Scooter extends Vehicle{

    void accelerate() {

    }

    int brakes(int wheels) {
        return 0;
    }
}
class Car extends Vehicle{


    void accelerate() {
        System.out.println("Car is Accelerated");

    }

    int  brakes(int wheels) {
        return wheels;

    }

    @Override
    void honks() {
        System.out.println("car is honked");
    }
}
