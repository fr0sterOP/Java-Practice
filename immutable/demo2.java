package immutable;

public class demo2 {

    public static void main(String[] args) {
        College2 college = new College2("Silver Oak College", "Ahmedabad");
        Student2 s1 = new Student2(20, "John", college);

        System.out.println(s1.getCollege().name); // Output: Silver Oak College

        s1.getCollege().name = "Aditya Silver Oak College"; // Modifying the college name
        System.out.println(s1.getCollege().name); // Output: Silver Oak College (remains unchanged due to defensive
                                                  // copy)
    }
}

// Immutable class
// Defensive copy of college (non primitive)
final class Student2 {
    private final int age;
    private final String name;
    private final College2 college;

    Student2(int age, String name, College2 college) {
        this.age = age;
        this.name = name;
        this.college = new College2(college.name, college.address); // Defensive copy
    }

    // Getter methods
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public College2 getCollege() {
        return new College2(college.name, college.address); // Defensive copy
    }
}

// Mutable class
class College2 {
    String name;
    String address;

    College2(String name, String address) {
        this.name = name;
        this.address = address;
    }
}