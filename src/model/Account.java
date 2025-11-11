package model;


import exception.InsufficientBalanceException;

public class Account{
    private long accountNumber;
    private String holderName;
    private AccountType accountType;
    private double balance;

//    Constructor
    public Account(String holderName, AccountType accountType, long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
    }

//    method to deposit money into account, it is void because it will return nothing, it will just check if the amount
//    is positive then it will add that amount to the balance amount.
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Deposit amount must be greater than 0.");
            return;
        }
        this.balance += amount;
        System.out.println("Deposited "+amount);
    };
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance, you have " + balance);
        }

        this.balance -= amount;
        System.out.println("Successfully withdrawn" + amount);
    };

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

//    to display account information
    @Override
    public String toString() {
        return "Account{" +
                "Account Number=" + accountNumber +
                ", Holder Name='" + holderName + '\'' +
                ", Type=" + accountType +
                ", Balance=₹" + balance +
                '}';
    }
}
