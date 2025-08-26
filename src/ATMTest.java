/**
 * Program Description: ATM Test program demonstrating bank operations with interactive menu.
 *
 * @author Young Min Kim
 * @version 1.0
 * @since 25 Aug 2025
 */
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ATMTest {
    private static final String FILE_NAME = "accounts.txt";
    private static ArrayList<BankAccount> accounts = new ArrayList<>();
    private static char userChoice;
    private static final char EXIT = '0';
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadAccountsFromFile();

        do {
            clearConsole();
            displayMenu();
            getUserChoice();
            executeCommand();
        } while(userChoice != EXIT);

        saveAccountsToFile();

        clearConsole();
        System.out.println("===================================");
        System.out.println(" Thank you for using our Bank System ");
        System.out.println(" Have a great day! Goodbye! ");
        System.out.println("===================================");
    }


    public static void displayMenu() {
        System.out.println(" ___________________________________");
        System.out.println("|      BANK ACCOUNT SYSTEM          |");
        System.out.println("|-----------------------------------|");
        System.out.println("| 1. Create Saving Account          |");
        System.out.println("| 2. Create Checking Account        |");
        System.out.println("| 3. Deposit                        |");
        System.out.println("| 4. Withdraw                       |");
        System.out.println("| 5. View Summary                   |");
        System.out.println("| 0. Save and Exit                  |");
        System.out.println("|___________________________________|");
        System.out.print(" Enter your choice: ");
    }

    public static void getUserChoice() {
        userChoice = scanner.next().charAt(0);
        scanner.nextLine(); // consume newline
    }

    public static void executeCommand() {
        clearConsole();
        switch (userChoice) {
            case '0' -> System.out.println("Exiting...");
            case '1' -> createAccount("Savings");
            case '2' -> createAccount("Checking");
            case '3' -> depositMenu();
            case '4' -> withdrawMenu();
            case '5' -> viewSummary();
            default -> System.out.println("Invalid Choice!");
        }
        pressEnterToContinue();
    }

    public static void createAccount(String type) {
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Account ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Initial Balance: ");
        double balance = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter Annual Interest Rate: ");
        double rate = Double.parseDouble(scanner.nextLine());

        BankAccount acc = type.equals("Savings") ?
                new SavingsAccount(name, id, balance) :
                new CheckingAccount(name, id, balance);

        acc.setAnnualInterestRate(rate);
        acc.deposit(balance, "Initial Deposit");
        accounts.add(acc);
        System.out.println(type + " account created successfully!");
    }

    public static BankAccount findAccount() {
        System.out.print("Enter Account ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        for (BankAccount acc : accounts) {
            if (acc.getAccountID() == id) return acc;
        }
        System.out.println("Account not found!");
        return null;
    }

    public static void depositMenu() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter deposit amount: ");
            double amt = Double.parseDouble(scanner.nextLine());
            System.out.print("Enter description: ");
            String desc = scanner.nextLine();
            acc.deposit(amt, desc);
            System.out.println("Deposit successful!");
        }
    }

    public static void withdrawMenu() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter withdrawal amount: ");
            double amt = Double.parseDouble(scanner.nextLine());
            System.out.print("Enter description: ");
            String desc = scanner.nextLine();
            acc.withdraw(amt, desc);
            System.out.println("Withdrawal processed!");
        }
    }

    public static void viewSummary() {
        for (BankAccount acc : accounts) {
            System.out.println("\n---------------------------------");
            System.out.println("Account Type: " + (acc instanceof SavingsAccount ? "Savings" : "Checking"));
            System.out.println("Customer Name: " + acc.getCustomerName());
            System.out.println("Interest Rate: " + acc.getAnnualInterestRate() + "%");
            System.out.printf("Monthly Interest: $%.2f%n", acc.getMonthlyInterest());
            System.out.printf("Balance: $%.2f%n", acc.getBalance());
            System.out.println("\nTransactions:");
            // Fixed-width table header
            System.out.printf("%-4s %-12s %-12s %-30s%n", "Type", "Amount", "Balance", "Description");
            System.out.println("---------------------------------------------------------------");
            for (Transaction t : acc.transactions) {
                System.out.printf("%-4c $%-11.2f $%-11.2f %-30s%n",
                        t.getTransactionType(),
                        t.getAmount(),
                        t.getBalanceAfter(),
                        t.getDescription());
            }
            System.out.println("---------------------------------------------------------------\n");
        }
    }

    public static void saveAccountsToFile() {
        try(PrintWriter pw = new PrintWriter(new FileWriter("accounts.txt"))) {
            for(BankAccount acc : accounts) {
                pw.println("SUMMARY\n");
                pw.println("Account Type: " + (acc instanceof SavingsAccount ? "Savings" : "Checking"));
                pw.println("Customer Name: " + acc.getCustomerName());
                pw.println("Interest rate: " + acc.getAnnualInterestRate() + "%");
                pw.printf("Monthly Interest: $%.2f%n", acc.getMonthlyInterest());
                pw.printf("Balance: $%.2f%n%n", acc.getBalance());

                pw.println("Transactions:\n");
                pw.printf("%-4s %-15s %-15s %-25s%n", "Type", "amount", "balance", "Descriptions");
                for(Transaction t : acc.transactions) {
                    pw.printf("%-4c $%-14.2f $%-14.2f %-25s%n",
                            t.getTransactionType(),
                            t.getAmount(),
                            t.getBalanceAfter(),
                            t.getDescription());
                }
                pw.println("\n---------------------------------\n");
            }
        } catch(IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    public static void loadAccountsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            BankAccount acc = null;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("Account Type:")) {
                    acc = line.split(":")[1].equals("Savings") ?
                            new SavingsAccount("", 0, 0) :
                            new CheckingAccount("", 0, 0);
                } else if (line.startsWith("Customer Name:")) {
                    if (acc != null) acc.setCustomerName(line.split(":")[1]);
                } else if (line.startsWith("Interest Rate:")) {
                    if (acc != null) acc.setAnnualInterestRate(Double.parseDouble(line.split(":")[1]));
                } else if (line.startsWith("Transactions:")) {
                    while ((line = br.readLine()) != null && !line.equals("END_ACCOUNT")) {
                        if (line.trim().isEmpty()) continue;
                        String[] parts = line.split(",");
                        if (parts.length < 4) continue;
                        char type = parts[0].charAt(0);
                        double amount = Double.parseDouble(parts[1]);
                        double balanceAfter = Double.parseDouble(parts[2]);
                        String desc = parts[3];
                        acc.transactions.add(new Transaction(type, amount, balanceAfter, desc));
                    }
                    if (acc != null && !acc.transactions.isEmpty()) {
                        acc.balance = acc.transactions.get(acc.transactions.size() - 1).getBalanceAfter();
                        accounts.add(acc);
                        acc = null;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }

    public static void pressEnterToContinue() {
        System.out.println("\nPress \"ENTER\" to continue...");
        scanner.nextLine();
    }

    public static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
