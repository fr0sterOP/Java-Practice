package nums;

public class demo {
    public static void main(String[] args) {

        // int status = PaymentStatus.SUCCESS;

        // System.out.println(status); // Output: 1

        // int status2 = 100;

        // if (status == Role.ADMIN) {

        // }

        String status = PaymentStatus.SUCCESS;
        System.out.println(status); // Output: SUCCESS

        if (status == "sucess") {

        }
    }
}

/*
 * Problem with this approch
 * 1. Type Safety
 * 2. Poor Readability
 * 3. No grouping of related entities
 * 
 */

class PaymentStatus {
    public static final String SUCCESS = "SUCCESS";
    public static final String FAILED = "FAILED";
    public static final String PENDING = "PENDING";
}

class Role {
    public static final int USER = 1;
    public static final int ADMIN = 2;
    public static final int MANAGER = 2;
}