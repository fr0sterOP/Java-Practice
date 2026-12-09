package auto_unbox;

public class demo {
    public static void main(String[] args) {

        // Auto-boxing
        // int x = 10;
        // Integer y = x; // converting int to Integer auto-boxing

        // System.out.println("Value of x: " + x);
        // System.out.println("Value of y: " + y); // unboxing will happen here when we
        // print y

        // Unboxing
        // Integer a = 20; // auto-boxing
        // int b = a; // converting Integer to int unboxing

        // System.out.println("Value of a: " + a); // unboxing will happen here when we
        // print a
        // System.out.println("Value of b: " + b);

        int x = 50;
        printInteger(x); // auto-boxing will happen here when we pass x to the method

        Integer a = 10;
        Integer b = 20;

        int sum = a + b; // unboxing will happen here when we add a and b
        System.out.println("Sum: " + sum);
    }

    static void printInteger(Integer x) {
        System.out.println(x);
    }
}

/*
 * 1. Assignments
 * 2. Method calls
 * 3. Arithmetic operations
 */