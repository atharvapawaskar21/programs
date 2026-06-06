package Generics_And_Wrapper;

public class wrapperClasses {
    public static void main(String[] args) {

//        Integer obj = new Integer(12);


        Integer obj2 = Integer.valueOf("12");
        System.out.println(obj2*4);

        Boolean b = Boolean.valueOf(false);

        Integer obj3 = 12;//autoboxing

        int age = obj3;//unboxing
    }
}