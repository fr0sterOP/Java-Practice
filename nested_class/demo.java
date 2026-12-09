package nested_class;

public class demo {
    public static void main(String[] args) {
        Outer.Inner inner = new Outer.Inner();
        Outer outer = new Outer();
        inner.display(outer);
    }
}

// Static nested class

class Outer {

    static int x = 10;

    int y = 20;

    static class Inner {

        void display(Outer outer) {
            System.out.println("This is a static nested class");
            System.out.println("x = " + x);
            // System.out.println("y = " + y); // This would cause a compile error since y
            // is not static
            System.out.println("y = " + outer.y); // Accessing y through an instance of Outer
        }
    }
}

class BankAccount {

    private static class InterestCalculator {
        private static double calculateInterest(double principal, double rate) {
            return (principal * rate);
        }
    }

    public double computeInterest(double principal, double rate) {
        return InterestCalculator.calculateInterest(principal, 0.09);
    }

}