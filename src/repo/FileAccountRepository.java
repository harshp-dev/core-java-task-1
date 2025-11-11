package repo;
import model.Account;
import model.AccountType;

import java.io.BufferedReader;
import java.io.*;
import java.util.*;
public class FileAccountRepository {
    private static final String FILE_PATH = "data/accounts.txt";
    public List<Account> loadAccounts(){
        List<Account> accounts = new ArrayList<>();

        File file = new File(FILE_PATH);
        if(!file.exists()){
            return accounts;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                if(parts.length == 4){
                    long accountNumber = Long.parseLong(parts[0]);
                    String holderName =  parts[1];
                    AccountType accountType = AccountType.valueOf(parts[2]);
                    double balance = Double.parseDouble(parts[3]);

                    Account account = new Account(holderName, accountType, accountNumber, balance);
                    accounts.add(account);
                }
            }
        }catch (IOException e){
            System.out.println("Error reading file" + e.getMessage());
        }
        return accounts;
    }

    public void saveAccounts(List<Account> accounts){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for(Account acc : accounts){
                String line = acc.getAccountNumber() + "," + acc.getHolderName() + "," + acc.getAccountType() + "," + acc.getBalance();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Accounts saved successfully");
        } catch (IOException e) {
            System.out.println("Error writing file " + e.getMessage());
        }
    }
}
