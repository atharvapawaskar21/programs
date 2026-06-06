package practiceJava;

public class rectangle {
    int length, breadth;

    rectangle() {
        this(1, 1); // calls parameterized constructor
    }

    rectangle(int l, int b) {
        this.length = l;
        this.breadth = b;
    }

    void display() {
        System.out.println("Length: " + length + ", Breadth: " + breadth);
    }

    public static void main(String[] args) {
        rectangle r1 = new rectangle(); // Calls default constructor
        r1.display();

        rectangle r2 = new rectangle(5, 10); // Calls parameterized constructor
        r2.display();
    }
}

