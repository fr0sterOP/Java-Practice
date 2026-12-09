package nested_class;

public class inner {
    public static void main(String[] args) {
        Outer1 outer = new Outer1();
        Outer1.Inner1 inner = outer.new Inner1();
        inner.display();
    }
}

// Inner class

class Outer1 {

    int x = 10;

    class Inner1 {
        int x = 20;

        void display() {
            System.out.println(x); // This will print 20, the value of x in Inner1
            System.out.println(Outer1.this.x); // This will print 10, the value of x in Outer1
        }
    }
}