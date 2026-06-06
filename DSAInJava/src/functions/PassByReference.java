package functions;

import java.util.Arrays;

public class PassByReference {
    public static void modifyArray(int arr[]){
        arr[0] = 100;
        System.out.println("Inside function : "+ Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int myArr[] = {1,2,3,4,5};

        modifyArray(myArr);
        System.out.println("Inside main : "+Arrays.toString(myArr));
    }

}
