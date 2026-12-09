package interf;

public class demo5 {
    public static void main(String[] args) {
        C1 c = new C1();
        c.fun();
    }
}

// Java Resolution priority rule

interface A1 {
    default void fun() {
        System.out.println("Inside A interface");
    }
}

class B1 {
    public void fun() {
        System.out.println("Inside B class");
    }
}

class C1 extends B1 implements A1 {
    @Override
    public void fun() {
        System.out.println("Inside C class");
    }
}
