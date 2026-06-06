package oops4;

public class learnInterfaces {
    public static void main(String[] args) {
        Monkey m1 = new Monkey();
        m1.walks();
        m1.sings();
        m1.drinks();
        m1.eats();

        System.out.println(Animal.legs);

    }
}
interface Animal{
    int legs = 4;
    void walks();
    void drinks();
    default void eats(){
        System.out.println("Monkey Eats");
    }
}
interface Human{
    void sings();
    void drinks();
}
class Monkey implements Animal,Human{
    public void walks(){
        System.out.println("Monkey walks");
    }
    public void sings(){
        System.out.println("Human sings");
    }
    public void drinks(){
        System.out.println("Monkey is drinking");
    }
}
