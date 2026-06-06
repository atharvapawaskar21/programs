package practiceJava;

import java.util.Scanner;
public class nonRepeatedCharacters {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String input = sc.nextLine();
        input = input.toLowerCase();


        for(int i = 0;i<input.length();i++){
            char ch = input.charAt(i);

//            if(ch=='')
//                continue;

            if(input.indexOf(ch) == input.lastIndexOf(ch)){
                System.out.println("Non repeated characters : "+ch);
            }




        }
    }
}
