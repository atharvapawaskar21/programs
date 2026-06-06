package strings;


public class stringBasics {
    public static void main(String[] args) {
        String name = "Atharva";//yaha pe name aur sameName ke variable ne same jagah pe point kiya hai
                                // to fir ye string constant pool me hai
        String sameName = "Atharva";
        String newNAme = new String("AthaRva");//yaha pe newName HEap memory me store hua hai
                                                       // new keyword ki vajah se

        System.out.println(name);
        System.out.println(sameName);

//        if(name == sameName){
//            System.out.println("Both are same");
//        }
//        if(name == newNAme){
//            System.out.println("both are same");
//        }else{
//            System.out.println("Both are not same");
//        }

         if(name.equalsIgnoreCase(newNAme)){
             System.out.println("name and newName are same.");
         }else{
             System.out.println("Not same.");
         }

    }
}
