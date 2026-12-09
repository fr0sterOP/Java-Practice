package inheritan;

public class in {

    public static void main(String[] args) {
        // EngineeringStudent2 es1 = new EngineeringStudent2();
        // es1.name = "Shivam";
        // es1.age = 24;
        // es1.rollNo = 10;
        // es1.college = "GTU";

        EngineeringStudent2 es1 = new EngineeringStudent2("Shivam", 24, 102, "GTU");

        es1.print();
    }
}

class Student2 {
    String name;
    int age;
    int rollNo;
    int x;

    Student2(String name, int age, int rollNo) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }

    void print() {
        System.out.println(name + " , " + age + " , " + rollNo);
    }
}

class EngineeringStudent2 extends Student2 {
    String college;
    int x;

    EngineeringStudent2(String name, int age, int rollNo, String college) {
        super(name, age, rollNo);
        this.college = college;
    }

    void print() {
        super.print();
        System.out.println(college);
    }
}