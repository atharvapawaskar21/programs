package javaConditionalStatements;


import java.util.*;

class ifElseifStatements {


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("enter grade: ");
        int marks = sc.nextInt();
        ifElseifStatements.studentGrade(marks);

    }


    public static void studentGrade(int marks) {

        if (marks >= 90){
            System.out.println("Grade A");
        } else if(marks >= 70){
            System.out.print("Grade B");
        }else if(marks >= 50){
            System.out.println("Grade c");
        }else if(marks >= 35){
            System.out.println("Grade D");
        } else{
            System.out.println("Fail");
        }


    }
}