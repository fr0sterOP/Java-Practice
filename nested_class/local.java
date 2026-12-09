package nested_class;

public class local {

    public static void main(String[] args) {
        Outer2 outer = new Outer2();
        outer.greet();

    }
}

// Local class

class Outer2 {

    int x = 10;

    void greet() {

        class Local {
            void sayHello() {
                System.out.println("Hello from Local class");
            }
        }

        Local local = new Local();
        local.sayHello();
    }
}