package bank_application;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankApplication {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankService bankService = new BankService();
        int choice = 0;

        System.out.println("🏦 Welcome to the Console Bank Application 🏦");

        do {
            System.out.println("\n=========================");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Account Details");
            System.out.println("6. List All Accounts");
            System.out.println("7. Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter Account Number: ");
                        String accNumber = scanner.nextLine();
                        System.out.print("Enter Account Holder Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Initial Deposit: ");
                        double initBal = scanner.nextDouble();
                        bankService.createAccount(accNumber, name, initBal);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNumber = scanner.nextLine();
                        System.out.print("Enter Amount to Deposit: ");
                        double depAmount = scanner.nextDouble();
                        bankService.deposit(accNumber, depAmount);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNumber = scanner.nextLine();
                        System.out.print("Enter Amount to Withdraw: ");
                        double wdAmount = scanner.nextDouble();
                        bankService.withdraw(accNumber, wdAmount);
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNumber = scanner.nextLine();
                        bankService.showBalance(accNumber);
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        accNumber = scanner.nextLine();
                        bankService.showAccountDetails(accNumber);
                        break;

                    case 6:
                        bankService.listAllAccounts();
                        break;

                    case 7:
                        System.out.println("Thank you for using the Bank Application!");
                        break;

                    default:
                        System.out.println("❌ Invalid choice. Try again!");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠️ Invalid input! Please enter numbers only.");
                scanner.nextLine(); // clear buffer
            }
        } while (choice != 7);

        scanner.close();
    }
}
