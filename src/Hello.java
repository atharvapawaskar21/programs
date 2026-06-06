public class Hello {
    public static void main(String[] args){
        int i =0;
        System.out.println("arguments are:");
        do {
            System.out.println(args[i]);
            i++;
        }
        while(i<args.length);


    }
}

