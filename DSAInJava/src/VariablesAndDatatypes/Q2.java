package VariablesAndDatatypes;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        float a,b,c;
        float gp1,gp2,gp3;
        double cgpa;

        System.out.println("calculate Cgpa of the student :-");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of Dbms:");
         a = sc.nextFloat();
        System.out.println("Enter marks of Autoamata:");
         b = sc.nextFloat();
        System.out.println("Enter marks of OE:");
         c = sc.nextFloat();

         gp1 = a/10;
         gp2 = b/10;
         gp3 = c/10;

         cgpa = (gp1+gp2+gp3)/3.0;

        System.out.println("Gradepoint of Dbms:"+gp1);
        System.out.println("Gradepoint of Automata:"+gp2);
        System.out.println("Gradepoint of OE:"+gp3);
        System.out.println("Cgpa of the student:"+cgpa);
        sc.close();

    }
}
