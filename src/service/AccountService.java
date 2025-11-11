package service;

import exception.InsufficientBalanceException;
import model.Account;
import model.AccountType;
import repo.FileAccountRepository;
import java.util.*;

public class AccountService {
    private final FileAccountRepository repo;
    private final List<Account> accounts;

    public AccountService(FileAccountRepository repo) {
        this.repo = repo;
        this.accounts = new ArrayList<>(repo.loadAccounts());
    }

//    to create account
    public Account createAccount(String holderName, AccountType accountType, double initialDeposit ) {
        if(initialDeposit < 0){
             System.out.println("Initial deposit can't be negative");
            return null;
        }
        long newAccountNumber = generateAccountNumber();
        Account account = new Account(holderName, accountType, newAccountNumber, initialDeposit);
        accounts.add(account);
        repo.saveAccounts(accounts);
        System.out.println("Account created" + newAccountNumber);
        return account;
    };

//        to generate account number
    private long generateAccountNumber() {
        long max = 1000;
        for(Account acc : accounts){
            if(acc.getAccountNumber() > max){
                max = acc.getAccountNumber();
            }
        }
        return max + 1;
    }
//    Display all account
    public List<Account> getAccounts() {
        return new ArrayList<>(accounts);
    }
//    deposit money to account
    public void deposit(long accountNumber, double amount){
        Account account = findByAccountNumber(accountNumber);
        if(account == null){
            System.out.println("account not found");
            return;
        }
        account.deposit(amount);
        repo.saveAccounts(accounts);
    }
// withdraw money
    public void withdraw(long accountNumber, double amount) throws InsufficientBalanceException {
        Account account = findByAccountNumber(accountNumber);
        if(account == null){
            System.out.println("accout not found");
            return;
        }
        account.withdraw(amount);
        repo.saveAccounts(accounts);
    }
// get balance from account number
    public double getBalance(long accountNumber) {
        Account account = findByAccountNumber(accountNumber);
        if(account == null){
            System.out.println("account not found");
            return -1;
        }
        System.out.println("Current balance: " + account.getBalance());
        return account.getBalance();
    }
    private Account findByAccountNumber(long accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }
}
