package Poly;

public class poly {
    public static void main(String[] args) {
        A a = new A();
        a.fun();

        // A a = new B();
        // B b = new B();
        // System.out.println(a.x);
        // System.out.println(b.x);
    }
}

/*
 * Static -> They belong to class and not to object. So, they are not
 * overridden. They are hidden.
 * Private -> They are not inherited. So, they are not overridden. They are
 * hidden.
 * Final -> They cannot be overridden. So, they are hidden.
 * Fields/Variables -> They can not be polymorphic. They are hidden.
 * 
 * 
 * Final class -> You cannot extend a final class to child class. So, they are
 * not overridden. They are hidden.
 */

class A {
    static void fun() {
        System.out.println("Hello");
    }

    private void fun1() {
        System.out.println("Hello");
    }

    final void fun2() {
        System.out.println("Hello");
    }
}

class B extends A {
    static void fun() {
        System.out.println("Hi");
    }

    private void fun1() {
        System.out.println("Hi");
    }

    /*
     * it will give error because final methods cannot be overridden
     * final void fun2() {
     * System.out.println("Hi");
     * }
     */
}

// class A {
// int x = 10;
// }

// class B extends A {
// int x = 20;
// }