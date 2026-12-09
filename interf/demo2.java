package interf;

public class demo2 {

}

// Multiple Inheritance --> Interfaces

interface A {
    void fun();
}

interface B {
    void fun2();
}

class C implements A, B {
    @Override
    public void fun() {

    }

    @Override
    public void fun2() {

    }
}

// Interface inheritance
interface Animal {
    void eat();
}

interface Dog extends Animal {
    void bark();
}

class StreetDog implements Dog {

    @Override
    public void eat() {
        System.out.println("Eating");
    }

    @Override
    public void bark() {
        System.out.println("Barking");
    }
}