package oops2;

public class vehicle {

    final int gears =4;
    public static void main(String[] args) {
        vehicle v1 = new vehicle(8);
//        v1.gears = 6;
        System.out.println("vehicle has "+ v1.gears+" gears");
    }



        int wheelsCount;

        String model;


        void start () {
            System.out.println("Vehicle is starting");
        }
        vehicle(){//constructor with no parameters
            System.out.println("Vehicle contains v8 engine");
        }
        vehicle(int wheelsCount){ //constructor with parameters
            this.wheelsCount = wheelsCount;
            System.out.println("vehicle has wheels"+this.wheelsCount);
        }
        final void accelerate(){
            System.out.println("Vehicle is accelerating");
        }


    }



