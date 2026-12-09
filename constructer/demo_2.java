package constructer;

public class demo_2 {
    public static void main(String[] args) {
        Student s1 = new Student("Shivam", 24, 102, "GTU");

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNumber);
        System.out.println(s1.college);

        // Student s2 = new Student(); // it will use default constructor
    }
}

class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    // default connstructor
    Student() {
    }

    Student(String n, int a, int rn, String c) { // if consturctor is already declared then we have to make default if
                                                 // you dont want to give perameter to the new keyword in void function
        name = n;
        age = a;
        rollNumber = rn;
        college = c;
    }

    void markAttendance() {
        System.out.println("Attendance marked for student " + name);
    }
}
