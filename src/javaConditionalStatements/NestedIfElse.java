package javaConditionalStatements;

public class NestedIfElse {
    public static void main(String[] args) {
        int a = 23;
        int b = 33;
        int c = 13;

        if(a>b) {
            System.out.println(" a si greater than b");
            if (a > c) {
                System.out.println("a is greter than c");
                System.out.println("a is largest" + a);

            } else {
                System.out.println("c is greater than b");
                System.out.println("c is largest" + c);

            }
        }else{
                System.out.println("b is greater than a");
                if(b>c){
                    System.out.println("b is greater than c");
                    System.out.println("b is largest " +b);

            }else{
                    System.out.println("c is largest "+c);
                }
        }

            int x= 23;
            int y= 21;
            int z = 100;
            int max = 0;


            max = x>y ? x>z? x:z: y>z ?y :z;  //ternary operators ?,:
            System.out.println("Value of max "+max);
        }
    }

