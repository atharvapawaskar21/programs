package strings;

import java.util.Scanner;

public class additionOfStrings {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you firstName:");
        String firstName = sc.nextLine();

        System.out.println("enter your lastName:");
        String lastName = sc.next();

        System.out.println("Your fullname is "+firstName+ " "+lastName );
        System.out.println(firstName+lastName);
    }
}
