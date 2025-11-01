import java.util.Scanner;

/**
 * ChequeManagementSystem.java
 * Main driver class containing the execution logic and user interface.
 */
public class ChequeManagementSystem {

    public static void main(String[] args) {
        // Instantiate the Bank object (Composition: Bank 'has-a' set of Accounts and Cheques)
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- Welcome to the Simple Cheque Management System ---");
        
        while (running) {
            System.out.println("\nSelect an operation:");
            System.out.println("1. Display All Accounts");
            System.out.println("2. Issue New Cheque");
            System.out.println("3. Clear Cheque (Process Payment)");
            System.out.println("4. Display All Cheques");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        bank.displayAllAccounts();
                        break;

                    case 2:
                        System.out.print("Enter Source Account ID: ");
                        String sourceId = scanner.nextLine();
                        System.out.print("Enter Payee Name: ");
                        String payee = scanner.nextLine();
                        System.out.print("Enter Cheque Amount: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();
                        bank.issueCheque(sourceId, payee, amount);
                        break;

                    case 3:
                        System.out.print("Enter Cheque Number to Clear: ");
                        String chequeNum = scanner.nextLine();
                        bank.clearCheque(chequeNum);
                        break;

                    case 4:
                        bank.displayAllCheques();
                        break;

                    case 5:
                        running = false;
                        System.out.println("Thank you for using the system. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a valid number for the choice.");
                scanner.nextLine(); // Clear the invalid input
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
