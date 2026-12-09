package immutable;

public class demo {

    public static void main(String[] args) {
        College college = new College("Silver Oak College", "Ahmedabad");
        Student s1 = new Student(20, "John", college);

        System.out.println(s1.getCollege().name); // Output: Silver Oak College

        s1.getCollege().name = "Aditya Silver Oak College"; // Modifying the college name
        System.out.println(s1.getCollege().name); // Output: Aditya Silver Oak College
    }
}

// Immutable class

// (not purly immutable because of the constructor)
final class Student {
    private final int age;
    private final String name;
    private final College college;

    Student(int age, String name, College college) {
        this.age = age;
        this.name = name;
        this.college = college;
    }

    // Getter methods
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public College getCollege() {
        return college;
    }
}

// Mutable class
class College {
    String name;
    String address;

    College(String name, String address) {
        this.name = name;
        this.address = address;
    }
}