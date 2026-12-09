package objectc;

import java.util.Objects;

import Poly.poly;

public class demo_to_string {

    public static void main(String[] args) throws CloneNotSupportedException {
        Student s1 = new Student();
        s1.name = "John";
        s1.age = 20;

        System.out.println(s1); // Output: Student{name='John', age=20}

        Student s2 = new Student();
        s2.name = "John";
        s2.age = 20;

        // System.out.println(s1.equals(s2)); // Output: false (different object
        // references)
        // // System.out.println(s1 == s2); // Output: false (different object
        // references)

        // System.out.println(s1.hashCode() == s2.hashCode()); // Output: false
        // (different hash codes)

        // System.out.println(s1.getClass().getName()); // Output: objectc.Student

        // System.out.println(s1 instanceof Student); // Output: true

        Student s3 = (Student) s1.clone();
        System.out.println(s3); // Output: Student{name='John', age=20}
    }
}

// instanceOf operator -> Check if object is an instance of a specific class or
// any of its subclass.

class Student implements Cloneable {
    String name;
    int age;

    @Override
    public String toString() {
        return (name + " , " + age);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true; // Same object reference
        }

        if (this == obj) {
            return true; // Same object reference
        }

        if (obj.getClass() != this.getClass()) {
            return false; // Different classes
        }

        Student s = (Student) obj;
        return this.name.equals(s.name) && this.age == s.age; // Compare name and age for equality
    }

    @Override
    public int hashCode() {
        // int result = 17; // Start with a non-zero constant
        // result = 31 * result + age; // Include age in the hash code
        // result = 31 * result + ((name == null) ? 0 : name.hashCode()); // Include
        // name's hash code
        // return result;

        return Objects.hash(name, age); // Use Objects.hash() for a concise hash code implementation
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // Call the superclass's clone() method
    }
}
