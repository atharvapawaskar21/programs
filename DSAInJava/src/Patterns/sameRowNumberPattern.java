package Patterns;

import java.util.Scanner;

public class sameRowNumberPattern{
    public static void print2(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of SameRowNumber: ");
        int n = sc.nextInt();
        print2(n);
    }
}