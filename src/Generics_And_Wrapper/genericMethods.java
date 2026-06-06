package Generics_And_Wrapper;

public class genericMethods {
    public static void main(String[] args) {
        printdata("hello");
        printdata(123);
        printdata(false);

        genericMethods obj = new genericMethods();
        obj.doubleData(123);
       // obj.doubleData("123");

        customClass custom = new customClass();
        //obj.doubleData(custom);
    }
    static <E> void printdata(E data){
        System.out.println(data);
    }
    <E extends Number> void doubleData(E data){
        System.out.println(data);
    }
}
class customClass{

}
