import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        boolean exit = false;

        System.out.println("🏦 Welcome to Simple Banking Information System");

        while (!exit) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Holder Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double deposit = sc.nextDouble();
                    bank.createAccount(name, deposit);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    String accNoD = sc.next();
                    System.out.print("Enter Deposit Amount: ");
                    double amtD = sc.nextDouble();
                    bank.deposit(accNoD, amtD);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String accNoW = sc.next();
                    System.out.print("Enter Withdrawal Amount: ");
                    double amtW = sc.nextDouble();
                    bank.withdraw(accNoW, amtW);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String accNoB = sc.next();
                    bank.checkBalance(accNoB);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    String accNoT = sc.next();
                    bank.showTransactionHistory(accNoT);
                    break;

                case 6:
                    exit = true;
                    System.out.println("👋 Thank you for using the Banking System!");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
