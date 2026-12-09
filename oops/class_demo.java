package oops;

public class class_demo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Shivam";
        s1.age = 23;
        s1.rollNumber = 10;
        s1.college = "Silver Oak College";

        s2.name = "Avnish";
        s2.age = 23;
        s2.rollNumber = 10;
        s2.college = "Aditya Silver Oak College";

        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();

    }
}

class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    void markAttendance() {
        System.out.println("Attendance marked by " + name);
    }

    void print() {
        System.out.println(name + " , " + age + " , " + rollNumber + " , " + college);
    }
}
