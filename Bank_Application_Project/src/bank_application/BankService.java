package bank_application;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

public class BankService {
	private HashMap<String, BankAccoount> accounts;
    private final String DATA_FILE = "bank_data.txt";

    public BankService() {
        accounts = new HashMap<>();
        loadAccounts();
    }

    // Create new account
    public void createAccount(String accNumber, String holderName, double initialBalance) {
        if (accounts.containsKey(accNumber)) {
            System.out.println("❌ Account number already exists!");
            return;
        }
        BankAccoount newAccount = new BankAccoount(accNumber, holderName, initialBalance);
        accounts.put(accNumber, newAccount);
        saveAccounts();
        System.out.println("✅ Account created successfully!");
    }

    // Deposit
    public void deposit(String accNumber, double amount) {
        BankAccoount account = accounts.get(accNumber);
        if (account != null) {
            account.deposit(amount);
            saveAccounts();
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // Withdraw
    public void withdraw(String accNumber, double amount) {
        BankAccoount account = accounts.get(accNumber);
        if (account != null) {
            account.withdraw(amount);
            saveAccounts();
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // Show balance
    public void showBalance(String accNumber) {
        BankAccoount account = accounts.get(accNumber);
        if (account != null) {
            System.out.println("💰 Current Balance: $" + account.getBalance());
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // Show account details
    public void showAccountDetails(String accNumber) {
        BankAccoount account = accounts.get(accNumber);
        if (account != null) {
            account.displayDetails();
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // Show all accounts
    public void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            for (BankAccoount account : accounts.values()) {
                account.displayDetails();
            }
        }
    }

    // Save accounts to file
    @SuppressWarnings("unchecked")
    private void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("⚠️ Error saving account data: " + e.getMessage());
        }
    }

    // Load accounts from file
    @SuppressWarnings("unchecked")
    private void loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            accounts = (HashMap<String, BankAccoount>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh...");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠️ Error loading data: " + e.getMessage());
        }
    }
}
