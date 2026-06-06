package oops1;

public class MethodOverloading {
    public static void main(String[] args) {

        Greet g1 = new Greet();
        g1.greetings();
//        g1.greetings("Atharva");
//        g1.greetings("Pink");
        g1.greetings("Atharva",5);

    }
}
class Greet {

    void greetings() {
        System.out.println("Hello,Good Morning!!");
    }

    void greetings(String name) {
        System.out.println("Hello," + name + "Good Morning");

    }

//    void greetings (String color){ // it gives an error
//        System.out.println("Color is "+color+"Very good color");
//    }
    void greetings(String name, int count){
        for(int i =0;i<count;i++){
            System.out.println("Hello "+name+",How are you");
        }
    }
}
