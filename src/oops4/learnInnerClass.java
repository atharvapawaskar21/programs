package oops4;

public class learnInnerClass {

    class Toy{
        int price;
    }
    static class Playstation{
        int price;
    }

    public static void main(String[] args) {
//        learnInnerClass obj  = new learnInnerClass();
//        Toy toy = obj.new Toy();
        Toy toy = new learnInnerClass().new Toy();
        toy.price = 45;
        Playstation playstation = new learnInnerClass.Playstation();
    }
}
