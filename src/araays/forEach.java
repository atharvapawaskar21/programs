package araays;

public class forEach {
    public static void main(String[] args) {
        String names[] = {"Ram", "Atharva", "Priyank", "Harsh"};
        for (int i = 0; i < names.length; i++) {
            System.out.println("Name is " + names[i]);
        }

            for (String name : names) {
                System.out.println("For Each " + name);

        }
    }
}
