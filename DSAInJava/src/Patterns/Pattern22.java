package Patterns;

import java.util.Scanner;

import static java.util.Collections.min;

public class Pattern22 {
    public static void print22(int n){
        for(int i=0;i<2*n-1;i++){
            for(int j=0;j<2*n-1;j++){
                int top = i;
                int left =j;
                int right = (2*n-2)-j;
                int bottom = (2*n-2)-i;
                System.out.print(n-Math.min(Math.min(top,bottom),Math.min(left,right)));
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of pattern21 :");
        int n = sc.nextInt();
        print22(n);
    }
}
