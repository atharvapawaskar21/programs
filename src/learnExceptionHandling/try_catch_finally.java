package learnExceptionHandling;

public class try_catch_finally {
    public static void main(String[] args) {


       int a[] = new int[5];
//
//        System.out.println("Hello world");
//
//        try {
//            System.out.println(a[3]);
//
////        }catch(Exception e){
////            System.out.println("All exceptions are handled");
//        }finally {
//            System.out.println("This will run no matter what");
//        }
//
//        System.out.println("Bye world");
        try {
            getNumberFromArray(a);
        }catch(Exception e){
            System.out.println("catched the exception" + e.getMessage());
        }


    }
    static int getNumberFromArray(int a[]) throws ArrayIndexOutOfBoundsException{
        return a[8];
    }
}
