package araays;
import java.sql.SQLOutput;
import java.util.Arrays;

public class problemOnArrays {
    public static void main(String[] args) {
        int numbers[] = {23,45,32,5,2,54,65,66,77};
        int sum = 0;
        for(int number : numbers) {
            sum += number;
        }
            System.out.println("sum is "+sum);

        // by using for loop

//        sum = 0;
//
//        for (int i = 0; i < numbers.length; i++) {
//            sum += numbers[i];
//        }
//            System.out.println("sum is "+sum);




        int min = Integer.MAX_VALUE;
        for(int number : numbers){
            if(number < min){
                min = number;

            }
        }
        System.out.println("minimum is "+min);


        int[] array = {12,34,24,78,99,45,33,23};

        if(array.length<3){
            System.out.println("Array Doesn't have a third largest value");

        }else{
            Arrays.sort(array);
            int thirdLargest= array[array.length-3];

            System.out.println("The third Largest value is "+thirdLargest);
        }

    }
}
