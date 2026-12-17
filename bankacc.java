import java.util.Scanner;

class BankAccount {
    String name;
    int accNo;
    String type;
    double balance;

    Scanner sc = new Scanner(System.in);

    // Constructor
    BankAccount() {
        System.out.print("Enter depositor name: ");
        name = sc.nextLine();

        System.out.print("Enter account number: ");
        accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter account type: ");
        type = sc.nextLine();

        System.out.print("Enter initial balance: ");
        balance = sc.nextDouble();
    }

    // Deposit method
    void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        balance = balance + amount;
        System.out.println("Amount deposited successfully.");
    }

    // Withdraw method
    void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Display method
    void display() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Depositor Name: " + name);
        System.out.println("Account Number: " + accNo);
        System.out.println("Account Type: " + type);
        System.out.println("Balance: " + balance);
    }
}

public class bankacc {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();

        b.deposit();
        b.withdraw();
        b.display();
    }
}
