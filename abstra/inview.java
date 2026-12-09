package abstra;

public class inview {
    public static void main(String[] args) {
        Animal animal = new Dog("Sammy");
        animal.sound();
        animal.sleep();
    }
}

abstract class Animal {

    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void sound();

    final void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {

    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

/*
 * Abstract Classes
 * 
 * 1. Can not be instatiated directly. We can create reference variable of
 * abstract class but we can not create object of abstract class.
 * 
 * 2. Can contain abstract methods and concrete methods. Abstract methods are
 * declared
 * without implementation. Concrete methods are declared with implementation.
 * 
 * 3. Can contain normal methods, static methods, final methods, and abstract
 * methods.
 * 
 * 4. Is ment to be extended by other classes. It is used to provide a base for
 * subclasses to build upon.
 */
