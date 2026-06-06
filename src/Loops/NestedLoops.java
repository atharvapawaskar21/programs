package Loops;

public class NestedLoops {
    public static void main(String[] args) {
//        for (int count = 1; count <= 5; count++) {
//            for (int i = 1; i <= 5; i++) {
//                System.out.print(i + " ");
//            }
//            System.out.println("printed "+ count);
//        }
        for (int i = 0; i <= 20; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print( "* ");

            }
            System.out.println();

        }
        for(int i=1; i<=10;i++){
            int j = 0;
            while(j<=5){
                System.out.print(j+" ");
                j++;
            }
            System.out.println();
        }
    }
}