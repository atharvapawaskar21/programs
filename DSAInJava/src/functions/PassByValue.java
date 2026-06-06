package functions;

public class PassByValue {
    public static void doSomething(int num){
        num = num + 5;
        System.out.println("Inside Function : "+ num);
    }

    public static void main(String[] args) {
        int x= 10;
        doSomething(x);
        System.out.println("Inside main : "+x);
    }

}
