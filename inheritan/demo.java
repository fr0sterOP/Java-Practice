package inheritan;

public class demo {
    public static void main(String[] args) {

        // CSEEngineeringStudent cs1 = new CSEEngineeringStudent();

        EngineeringStudent es = new EngineeringStudent();
        es.markAttendance();
        es.attendLab();

        Student s1 = new Student();
        s1.markAttendance();
        // s1.attendLav();
    }
}

// Parent (Super Class) -> Child (Sub Class)

class Student { // Parent -> A
    String name;
    int age;

    void markAttendance() {
        System.out.println("Attendance Marked");
    }
}

class EngineeringStudent extends Student { // Child -> B
    void attendLab() {
        System.out.println("Lab Attended for engineering student");
    }
}

class MediacalStudent extends Student { // Child -> C
    void attendLab() {
        System.out.println("Lab Attended for mediacal student");
    }
}

// class CSEEngineeringStudent extends EngineeringStudent { // Multi-level
// inheritance
// void attendCSElab() {
// System.out.println("CSE lab Attended");
// }
// }
