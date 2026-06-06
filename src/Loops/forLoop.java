package Loops;
import java.util.Scanner;
public class forLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
//        for(int i=1;i<=10;i++){
//            System.out.println(n+" * "+i+" = "+i*n);

        int sum = 0;
        for(int i = 1;i<=n;i++) {
            sum += 2*i;
        }

            System.out.println("Sum is "+sum);



    }
}
