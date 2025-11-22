import java.util.*;

public class ATMSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM myATM = new ATM(5000); // Initial balance

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: ₹" + myATM.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depAmt = sc.nextDouble();
                    myATM.deposit(depAmt);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double wdAmt = sc.nextDouble();
                    myATM.withdraw(wdAmt);
                    break;

                case 4:
                    System.out.println("Thank you! Visit Again.");
                    return;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
