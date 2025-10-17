import java.util.*;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000;
        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> System.out.println("Balance: " + balance);
                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    balance += dep;
                    System.out.println("Updated Balance: " + balance);
                }
                case 3 -> {
                    System.out.print("Enter withdraw amount: ");
                    double wd = sc.nextDouble();
                    if (wd <= balance) {
                        balance -= wd;
                        System.out.println("Updated Balance: " + balance);
                    } else System.out.println("Insufficient Balance");
                }
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
