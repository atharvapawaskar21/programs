package methodsInJava;

public class methodParameters {
    public static void main(String[] args) {
        greet();
        int average = average(2, 4, true);//this term vanishes from the stack once the function has been called.
        int doubleOfAverage = average * 2;
        System.out.println("hello");//we are assign a variable to the function so that after it is called it will not vanish from the stack
        //if boolean value is not called the function will not work
        // you have to call every single parameter which is return in the function
        System.out.println(doubleOfAverage);
    }

    public static int average(int a, int b, boolean shouldAverage) {
        if (!shouldAverage) return -1;


        int avg = (a + b) / 2;
        System.out.println("The average is " + avg);
        return avg;
    }

    static void greet () {
            System.out.println(6);
            System.out.println(7);
            System.out.println("hello world");
        }
    }

