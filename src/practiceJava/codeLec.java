import java.io.IOException;

class codeLec
{
    static void show() throws ArithmeticException
    {
        System.out.println("show");
        throw new ArithmeticException();
    }
    public static void main(String[] args)
    {
        int a=20;
        try{
            show();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        System.out.println(a);
    }
}