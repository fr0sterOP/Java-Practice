package incapsul;

// Incapsulation
public class demo {
    public static void main(String[] args) {

        BankAccount ba = new BankAccount();
        ba.deposite(500);
        ba.withdraw(300);

        System.out.println(ba.getBalance());
    }

}

class BankAccount {
    private double balance;

    public void deposite(int ammount) {
        balance += ammount;
    }

    public void withdraw(int ammount) {
        balance -= ammount;
    }

    // getters/setters
    public double getBalance() {
        return balance;
    }
}

class Student {
    private String name;
    private int rollnumber;
    private int age;
    private String college;

    Student(String name, int rollnumber, int age, String college) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.age = age;
        this.college = college;
    }

    // getters and setters

    public String getname() {
        return name;
    }

    public void setName() {
        this.name = name;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege() {
        // Validations -. college should be real 
        this.college = college;
    }
}