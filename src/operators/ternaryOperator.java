package operators;

public class ternaryOperator {
    public static void main(String[] args) {
        int a= 23;
        int b= 21;
        int max =0;

//        if(a>b) {
//            max = a;
//        }else{
//            max =b;
//
//        }
        max = a>b ? a : b; //ternary operators ?,:
        System.out.println("Value of max "+max);
    }
}
