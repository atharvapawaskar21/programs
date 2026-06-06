package oops3.package2;
import oops3.learnPackage.Teacher;
public class MainInPackage2 extends Teacher
{
    public static void main(String[] args) {


        Teacher obj = new Teacher();
        obj.teachingClass = 15;
        System.out.println(obj.teachingClass);
//        obj.degree = "PHD";

        MainInPackage2 A = new MainInPackage2();
        A.studentsCount = 100;
        System.out.println(A.studentsCount);
    }
}
