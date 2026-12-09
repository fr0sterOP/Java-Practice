package functions;

public class type {
    public static void main(String[] args) {
        // Functions in Java

        greet(); // calling greet function
        sayHello("John"); // calling sayHello function with input
        int number = getNumber(); // calling getNumber function and storing output
        int product = multiply(5, 6); // calling multiply function with inputs and storing output

        // System.out.println(getNumber()); // calling getNumber function and printing
        // output directly

        System.out.println("Number: " + number);
        System.out.println("Product: " + product);
    }

    // No input and no output
    static void greet() {
        System.out.println("Hello");
        return; // return statement is optional for void functions
    }

    // input but no output
    static void sayHello(String name) {
        System.out.println("Hello " + name);
    }

    // no input but output
    static int getNumber() {
        return 42;
    }

    // input and output
    static int multiply(int a, int b) {
        return a * b; // int multiply = a * b;
                      // return multiply;
    }
}