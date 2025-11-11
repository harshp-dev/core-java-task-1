import model.Account;
import model.AccountType;
import repo.FileAccountRepository;
import service.AccountService;
import exception.InsufficientBalanceException;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final FileAccountRepository repo = new FileAccountRepository();
    private static final AccountService service = new AccountService(repo);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choiceLine = scanner.nextLine();

            int choice;
            try {
                choice = Integer.parseInt(choiceLine);
            } catch (NumberFormatException e) {
                System.out.println("please enter valid number\n");
                continue;
            }

            switch (choice) {
                case 1 -> handleCreateAccount();
                case 2 -> handleDisplayAll();
                case 3 -> handleDeposit();
                case 4 -> handleWithdraw();
                case 5 -> handleBalanceInquiry();
                case 6 -> {
                    running = false;
                    System.out.println("Closing");
                }
                default -> System.out.println("wrong option. Please choose between 1 and 6.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println(":Bac Bank:");
        System.out.println("1.Create account");
        System.out.println("2.Display all accounts");
        System.out.println("3.Deposit");
        System.out.println("4.Withdraw");
        System.out.println("5.Balance inquiry");
        System.out.println("6.Exit");
    }

    private static void handleCreateAccount() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Create Account");
        System.out.print("Enter holder name: ");
        String name = scanner.nextLine();
        if (name.isEmpty()) {
            System.out.println("name cannot be empty");
            return;
        }

        System.out.println("Select account type: 1. SAVING  2. CURRENT");
        System.out.print("Enter choice 1 or 2: ");
        String typeChoice = scanner.nextLine();

        AccountType type = switch (typeChoice) {
            case "1" -> AccountType.SAVING;
            case "2" -> AccountType.CURRENT;
            default -> {
                System.out.println("Invalid account type choice.");
                yield null;
            }
        };

        if (type == null) return;

        System.out.print("Enter initial deposit must be greater than 0");
        String depositLine = scanner.nextLine();

        double initialDeposit;
        initialDeposit = Double.parseDouble(depositLine);

        Account created = service.createAccount(name, type, initialDeposit);
        System.out.println("Account created");
    }

    private static void handleDisplayAll() {
        System.out.println(":All Accounts:");
        List<Account> accounts = service.getAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.println("AccNumber | Holder Name | Type | Balance");

        for (Account acc : accounts) {
            System.out.println(
                    acc.getAccountNumber() + " | " +
                            acc.getHolderName() + " | " +
                            acc.getAccountType() + " | " +
                            acc.getBalance()
            );
        }
    }

    private static void handleDeposit() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(":Deposit:");
        System.out.print("Enter account number: ");
        String accLine = scanner.nextLine();
        long accNum;
        try {
            accNum = Long.parseLong(accLine);
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }

        System.out.print("Enter deposit amount: ");
        String amtLine = scanner.nextLine();
        double amount;
        try {
            amount = Double.parseDouble(amtLine);
            if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number for amount.");
            return;
        }

        service.deposit(accNum, amount);
        service.getBalance(accNum);
    }

    private static void handleWithdraw() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(":Withdraw:");
        System.out.print("Enter account number: ");
        String accLine = scanner.nextLine();
        long accNum;
        try {
            accNum = Long.parseLong(accLine);
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        String amtLine = scanner.nextLine();
        double amount;
        try {
            amount = Double.parseDouble(amtLine);
            if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number for amount.");
            return;
        }

        try {
            service.withdraw(accNum, amount);
            service.getBalance(accNum);
        } catch (InsufficientBalanceException ex) {
            System.out.println("Operation failed: " + ex.getMessage());
        }
    }

    private static void handleBalanceInquiry() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(":Balance Inquiry:");
        System.out.print("Enter account number: ");
        String accLine = scanner.nextLine();
        long accNum;
        try {
            accNum = Long.parseLong(accLine);
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }

        double balance = service.getBalance(accNum);
        if (balance >= 0) {
            System.out.println("Balance for account number " + accNum + " is " + balance);
        }
    }
}
