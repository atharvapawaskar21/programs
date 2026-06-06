package scannerClass;

import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your age:");
//        int age = sc.nextInt();
//        System.out.println("Your age is " +age);
        System.out.println("Enter first Number:");
        float a = sc.nextFloat();
        System.out.println("Enter Second number:");
        int b = sc.nextInt();
        float result = a+b;
        System.out.println(result);
        System.out.println("addition of two numbers is "+result);
        sc.close();

    }
}
