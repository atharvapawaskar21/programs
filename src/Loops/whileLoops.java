package Loops;

import java.util.Scanner;

public class whileLoops {
    public static void main(String[] args) {
//        int i = 0;
//        while(i<5){
//            System.out.println(i);
//            i++;
//        }
        Scanner sc = new Scanner(System.in);
        boolean hasLearnt = false;
        while(!hasLearnt){
            System.out.println("Went to School,Tried to Learn");
            System.out.println("Have You Understood");
            hasLearnt = sc.nextBoolean();
        }
    }
}
