package oops1;

public class constructors {
    public static void main(String[] args) {

        Complex num1 = new Complex(2,5);
        Complex num2 = new Complex(5,6);
        num1.print();
        num2.print();
        System.out.println("Adding two nums");
        Complex result = num2.add(num1);
        System.out.println(num1);
        result.print();


    }
}
class Complex{
    int a,b;

    public Complex(int a,int b){
         this.a =a;
         this.b =b;
        System.out.println("An Object is Created");
    }

    void print(){

        System.out.println(a +" + "+b+"i");
    }

    Complex add(Complex num2){
        this.print();
        System.out.println(this);
        return new Complex(a+num2.a,b+num2.b);
    }


}
