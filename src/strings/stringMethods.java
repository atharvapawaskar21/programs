package strings;

public class stringMethods {
    public static void main(String[] args) {
        String name = "  AthArvA21  ";
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.trim());
        System.out.println("Priyank".startsWith("A"));
        System.out.println("Priyank".endsWith("K"));
        System.out.println("Priyank".equals("Priyank"));
        System.out.println("Priyank".equalsIgnoreCase("priyank"));
        System.out.println("Priyank".charAt(3));


        char temp = "Atharva".charAt(3);
        System.out.println(temp);

        int age = 123;
        String stringAge = String.valueOf(age);
        System.out.println(age+2); //125
        System.out.println(stringAge+2);//1232
//
//        String sentence = "I Love Java ,Java is nice..";
//        String newSentence = sentence.replace("Java","Python");
//
//        System.out.println(sentence);
//        System.out.println(newSentence);
//
//        System.out.println(sentence.contains("Java"));
//
//        String substring = sentence.substring(2);
//        System.out.println(substring);
//
//        String words[] = sentence.split(" ");
//        for(String word:words){
//        System.out.println(word);



        String color = "Brown";
        char letters[] = color.toCharArray();
        for(char letter :letters){
            System.out.println(letter);
        }

        String Animal = "";
        if(Animal.isEmpty()){
            System.out.println("empty");
        }

    }
}