package learnPolymorphism;


class Car {
    String model;

    int year;

    public Car(String model,int year){
        this.model = model;
        this.year = year;

    }
    @Override
    public int hashCode(){
        int initialNumber = 32;
        initialNumber += year;
        initialNumber += model.hashCode();
        return initialNumber;

    }

//    public boolean equals(Object obj){
//        Car that = (Car)obj;
//        if(this.model.equals(that.model) && this.year == that.year){
//            return true;
//        }
//        return false;
//    }


//    @Override
//    public String toString(){
//        return "Car ka model "+model+ " and year "+year;
//    }
}

public class learnObjectClass {


    public static void main(String[] args) {
        Car obj1 = new Car("Honda",2025);
        Car obj2 = new Car("Honda",2025);
        System.out.println(obj1.equals(obj2));
        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());
    }
}
