package functions;

public class demo_2 {

    static String name = "Avi"; // Global Scope i can use this in my whole code file

    public static void main(String[] args) {
        // Scope of a variable

        int x = 4; // Local Scope
        int y = 5;

        System.out.println(x + " , " + y);

        fun();
    }

    static void fun() {
        int x = 0;
        int y = 0;
        System.out.println(x + " , " + y); // Scope of variable is conclude inside {} this if it is not an argument or
                                           // delcare in onthere function
    }
}
