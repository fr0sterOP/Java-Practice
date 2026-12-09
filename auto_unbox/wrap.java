package auto_unbox;

public class wrap {
    public static void main(String[] args) {

        int x = 100;
        int y = 100;

        System.out.println(x == y); // true because both are primitive types and have same value

        Integer a = 200;
        Integer b = 200;

        System.out.println(a == b); // false because a and b are objects and have different memory addresses

        System.out.println(a.equals(b)); // true because a and b have same value
        System.out.println(a.intValue() == b.intValue()); // true because a and b have same value
    }
}
