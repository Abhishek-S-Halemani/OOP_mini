import java.util.Scanner;

class BankAccount {
    // Private fields (Encapsulation)
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    
    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.accountType = accountType;
    }
    
    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    // Setter methods (with validation)
    public void setAccountHolderName(String accountHolderName) {
        if (accountHolderName != null && !accountHolderName.trim().isEmpty()) {
            this.accountHolderName = accountHolderName;
        }
    }
    
    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    
    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            return true;
        } else {
            System.out.println("Insufficient balance or invalid amount!");
            return false;
        }
    }
    
    // Display account details
    public void displayAccountDetails() {
        System.out.println("\nAccount Details:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: $" + balance);
    }
}

class Bank {
    private BankAccount[] accounts;
    private int accountCount;
    private static final int MAX_ACCOUNTS = 100;
    
    // Constructor
    public Bank() {
        accounts = new BankAccount[MAX_ACCOUNTS];
        accountCount = 0;
    }
    
    // Add new account
    public boolean addAccount(BankAccount account) {
        if (accountCount < MAX_ACCOUNTS) {
            accounts[accountCount] = account;
            accountCount++;
            return true;
        }
        return false;
    }
    
    // Find account by account number
    public BankAccount findAccount(String accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }
    
    // Display all accounts
    public void displayAllAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts found!");
            return;
        }
        
        System.out.println("\n=== ALL BANK ACCOUNTS ===");
        for (int i = 0; i < accountCount; i++) {
            accounts[i].displayAccountDetails();
            System.out.println("-----------------------");
        }
    }
    
    // Get total bank balance
    public double getTotalBankBalance() {
        double total = 0;
        for (int i = 0; i < accountCount; i++) {
            total += accounts[i].getBalance();
        }
        return total;
    }
    
    // Get account count
    public int getAccountCount() {
        return accountCount;
    }
    
    // Transfer money between accounts
    public boolean transferMoney(String fromAccount, String toAccount, double amount) {
        BankAccount sender = findAccount(fromAccount);
        BankAccount receiver = findAccount(toAccount);
        
        if (sender == null || receiver == null) {
            System.out.println("One or both accounts not found!");
            return false;
        }
        
        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.println("Transfer successful!");
            return true;
        }
        return false;
    }
}

public class BankManagementSystem {
    private Bank bank;
    private Scanner scanner;
    
    public BankManagementSystem() {
        bank = new Bank();
        scanner = new Scanner(System.in);
    }
    
    public void displayMenu() {
        System.out.println("\n=== BANK MANAGEMENT SYSTEM ===");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Transfer Money");
        System.out.println("6. Display All Accounts");
        System.out.println("7. Display Bank Statistics");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    public void createAccount() {
        System.out.println("\n--- Create New Account ---");
        
        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();
        
        // Check if account already exists
        if (bank.findAccount(accNumber) != null) {
            System.out.println("Account already exists!");
            return;
        }
        
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Initial Deposit: $");
        double balance = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter Account Type (Savings/Current): ");
        String type = scanner.nextLine();
        
        BankAccount newAccount = new BankAccount(accNumber, name, balance, type);
        if (bank.addAccount(newAccount)) {
            System.out.println("Account created successfully!");
        } else {
            System.out.println("Cannot create account. Bank is full!");
        }
    }
    
    public void depositMoney() {
        System.out.println("\n--- Deposit Money ---");
        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();
        
        BankAccount account = bank.findAccount(accNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.print("Enter amount to deposit: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        account.deposit(amount);
        System.out.println("New Balance: $" + account.getBalance());
    }
    
    public void withdrawMoney() {
        System.out.println("\n--- Withdraw Money ---");
        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();
        
        BankAccount account = bank.findAccount(accNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.print("Enter amount to withdraw: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        account.withdraw(amount);
        System.out.println("New Balance: $" + account.getBalance());
    }
    
    public void checkBalance() {
        System.out.println("\n--- Check Balance ---");
        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();
        
        BankAccount account = bank.findAccount(accNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        account.displayAccountDetails();
    }
    
    public void transferMoney() {
        System.out.println("\n--- Transfer Money ---");
        System.out.print("Enter Sender Account Number: ");
        String fromAcc = scanner.nextLine();
        
        System.out.print("Enter Receiver Account Number: ");
        String toAcc = scanner.nextLine();
        
        System.out.print("Enter amount to transfer: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        bank.transferMoney(fromAcc, toAcc, amount);
    }
    
    public void displayBankStatistics() {
        System.out.println("\n--- Bank Statistics ---");
        System.out.println("Total Accounts: " + bank.getAccountCount());
        System.out.println("Total Bank Balance: $" + bank.getTotalBankBalance());
    }
    
    public void run() {
        int choice;
        
        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    transferMoney();
                    break;
                case 6:
                    bank.displayAllAccounts();
                    break;
                case 7:
                    displayBankStatistics();
                    break;
                case 8:
                    System.out.println("Thank you for using our Bank Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 8);
    }
    
    public static void main(String[] args) {
        BankManagementSystem system = new BankManagementSystem();
        system.run();
    }
}