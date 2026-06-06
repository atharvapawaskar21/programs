package oops2;

public class Car extends vehicle{



       String color;
//
//    void accelerate(){
//
//    }



        void start(){//Method Overriding

            super.start();
            System.out.println(this);
            System.out.println(this.model+"Car is starting");
            System.out.println(this.color+"is the color of the car");
        }
        Car(){
            super(2);
            System.out.println("Car is sexy...");

        }

    public static void main(String[] args) {


        Car c1 = new Car();
        System.out.println(c1.wheelsCount);
        c1.wheelsCount = 4;
        c1.model = "i10";
        c1.color = "Royal Grey";
        c1.start();
        System.out.println(c1.wheelsCount);
        }
}
