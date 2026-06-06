package learnExceptionHandling;

import java.sql.SQLOutput;

public class try_catch {
    public static void main(String[] args) {

        int a[] = new int[5];

        System.out.println("Hello guys");

        try {
            int result = 5 / 0;
            System.out.println(a[8]);
//        }catch(ArrayIndexOutOfBoundsException | ArithmeticException | NullPointerException e){
//        System.out.println("tried hard to access...");
//    }
        }catch(Exception e){
                System.out.println("All Exception handled");
            }

        System.out.println("bye Guys");
    }
}
