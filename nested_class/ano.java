package nested_class;

public class ano {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.introduce();

        Person p2 = new Guest();
        p2.introduce();

        Person p3 = new Person() {
            @Override
            void introduce() {
                System.out.println("I am an anonymous class");
            }
        };
        p3.introduce();
    }
}

// Anonymous class

class Person {

    void introduce() {
        System.out.println("I am a person");
    }
}

class Guest extends Person {
    @Override
    void introduce() {
        System.out.println("I am a guest");
    }
}