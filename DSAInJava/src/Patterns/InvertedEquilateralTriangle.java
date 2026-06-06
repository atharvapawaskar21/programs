package Patterns;
import java.util.Scanner;
public class InvertedEquilateralTriangle {
    public static void print6(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*(n-i)-1;j++){
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println(" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of InvertedEuilateral Triangle: ");
        int n = sc.nextInt();
        print6(n);
    }
}
