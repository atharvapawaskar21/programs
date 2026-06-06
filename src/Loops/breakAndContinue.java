package Loops;

import java.util.Scanner;

public class breakAndContinue {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter The number:");
//        int i = sc.nextInt();
//        for(i=1;i<=30;i++){
//            System.out.println(i);
//            if(i >=20)break;
//
//        }
        for(int i =1; i<=20; i++){
            if(i == 2 || i == 13)continue;
            if(i>=15)break;
            System.out.println("Give toffee to "+i);
        }
    }
}
