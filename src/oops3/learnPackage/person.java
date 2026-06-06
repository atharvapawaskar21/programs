package oops3.learnPackage;

public class person {
    public static int count = 0;

    public static final String scientificName = "Homo Sapiens";

    public person(){
        count++;
    }


    private int age ;

    boolean canBeChange = true;

    private String name;

    public void setAge(int age){
        if(canBeChange){
            if(age>0)
        this.age = age;
    }}

    boolean canBeAccessed = true;


    public int getAge(){
        if(canBeAccessed) return age;
        return -1;



        }
}
