package nums;

public class demo2 {

    public static void main(String[] args) {
        // int status = PaymentStatus3.SUCCESS;
        // System.out.println(status); // Output: 1

        PaymentStatus2 status = PaymentStatus2.SUCCESS;
        System.out.println(status); // Output: SUCCESS
    }
}

// ENUM - Enumeration (Enumerated type)
// ENUM -> Predefined set of constants

enum PaymentStatus2 {
    SUCCESS,
    FAILED,
    PENDING
}

class PaymentStatus3 {

    public static final int SUCCESS = 1;
    public static final int FAILED = 2;
    public static final int PENDING = 3;
}