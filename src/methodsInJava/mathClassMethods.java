package methodsInJava;


public class mathClassMethods {
    public static void main(String[] args) {
        int a = 3;
        int b = 7;

        System.out.println(Math.min(a,b));
        System.out.println(Math.max(a,b));
        System.out.println(Math.sqrt(16));
        System.out.println(Math.pow(b,a));
        System.out.println(Math.abs(-100));
        System.out.println(getRandom(10,20));
        System.out.println(Math.floor(3.7));
        System.out.println(Math.ceil(3.7));
        System.out.println(Math.round(4.5));
    }
    public static int getRandom(int a,int b) {
        return (int) (Math.random()*(b-a+1)+a);
    }
}
