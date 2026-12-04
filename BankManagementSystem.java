package dbms;


import java.io.*;
import java.util.*;

class Account {
    private int accountNumber;
    private String customerName;
    private String accountType;
    private double balance;

    public Account(int accountNumber, String customerName,
                   String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.accountType = accountType;
        this.balance = balance;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public String getCustomerName() {
        return customerName;
    }
    public String getAccountType() {
        return accountType;
    }
    public double getBalance() {
       return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
   @Override
    public String toString() {
        return String.format("%-10d %-15s %-10s %.2f",
                accountNumber, customerName,
                accountType, balance);
    }
}
public class BankManagementSystem {
    static final String FILE_NAME = "customers.csv";
    static ArrayList<Account> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
      loadAccounts();
        int choice;
        do {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Add Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Update Balance");
            System.out.println("5. Delete Account");
            System.out.println("6. Show Low Balance Accounts");
            System.out.println("7. Apply Penalty");
            System.out.println("8. Credit Interest");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addAccount();
                    break;
                case 2:
                    displayAccounts();
                    break;
                case 3:
                    searchAccount();
                    break;
                case 4:
                    updateBalance();
                    break;
                case 5:
                    deleteAccount();
                    break;
                case 6:
                    showLowBalanceAccounts();
                    break;
                case 7:
                    applyPenalty();
                    break;
                case 8:
                    creditInterest();
                    break;
                case 9:
                    saveAccounts();
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");   }
        } while (choice != 9);
    }
       static void loadAccounts() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("CSV file not found. Starting with empty records.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line = br.readLine(); // Skip Header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int accNo = Integer.parseInt(data[0]);
                String name = data[1];
                String type = data[2];
                double balance = Double.parseDouble(data[3]);
                accounts.add(new Account(accNo, name, type, balance));
            }
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
    static void saveAccounts() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            pw.println("AccountNo,CustomerName,AccountType,Balance");
            for (Account acc : accounts) {
                pw.println(acc.getAccountNumber() + "," +
                        acc.getCustomerName() + "," +
                        acc.getAccountType() + "," +
                        acc.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }
        static void addAccount() {

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (Account a : accounts) {
            if (a.getAccountNumber() == accNo) {
                System.out.println("Account Number Already Exists!");
                return;
            }
        }
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        accounts.add(new Account(accNo, name, type, balance));

       saveAccounts();

        System.out.println("Account Added Successfully!");
    }
    static void displayAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No Records Found.");
            return;
        }       
        System.out.printf("%-10s %-15s %-10s %s\n",
                "Acc No", "Name", "Type", "Balance");
        
        for (Account a : accounts) {
            System.out.println(a);
        }
    }
    static void searchAccount() {

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (Account a : accounts) {

            if (a.getAccountNumber() == accNo) {
                System.out.println("\nAccount Found:");
                System.out.println(a);
                return;
            }
        }
        System.out.println("Account Not Found!");
    }
    static void updateBalance() {

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        for (Account a : accounts) {

            if (a.getAccountNumber() == accNo) {

                System.out.println("Current Balance: " +
                        a.getBalance());

                System.out.print("Enter New Balance: ");
                double newBal = sc.nextDouble();

                a.setBalance(newBal);

                 saveAccounts();

                System.out.println("Balance Updated Successfully!");
                return;
            }
        }
        System.out.println("Account Not Found!");
    
}   static void showLowBalanceAccounts() {

    boolean found = false;
    System.out.println("\nAccounts Below Rs.5000");

    for (Account a : accounts) {
        if (a.getBalance() < 5000) {
           System.out.printf("%d %s %.2f\n",
                    a.getAccountNumber(),
                    a.getCustomerName(),
                    a.getBalance());

            found = true;
        }
    }
    if (!found) {
        System.out.println("No Low Balance Accounts.");
    }
}  static void applyPenalty() {

    boolean found = false;

    for (Account a : accounts) {

        if (a.getBalance() < 5000) {

            double oldBalance = a.getBalance();
            double newBalance = oldBalance - 150;

            a.setBalance(newBalance);

            System.out.println(
                    "Account: " + a.getAccountNumber());
            System.out.println(
                    "Old Balance: " + oldBalance);
            System.out.println(
                    "Penalty: 150");
            System.out.println(
                    "New Balance: " + newBalance);
            System.out.println();

            found = true;
        }
    }

    if (found) {
        saveAccounts();
    } else {
        System.out.println("No Accounts Qualified.");
    }
}
static void creditInterest() {
    boolean found = false;
    for (Account a : accounts) {

        if (a.getAccountType()
                .equalsIgnoreCase("Savings")) {
            double oldBalance = a.getBalance();
            double interest = oldBalance * 0.03;
            double newBalance = oldBalance + interest;

            a.setBalance(newBalance);
            System.out.println(
                    "Account: " + a.getAccountNumber());
            System.out.println(
                    "Old Balance: " + oldBalance);
            System.out.println(
                    "Interest: " +
                    String.format("%.2f", interest));
            System.out.println(
                    "New Balance: " +
                    String.format("%.2f", newBalance));
            System.out.println();
            found = true;
        }
    }}
        static void deleteAccount() {
            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();
            Iterator<Account> iterator = accounts.iterator();

            while (iterator.hasNext()) {
               Account a = iterator.next();

                if (a.getAccountNumber() == accNo) {
                    iterator.remove();
                saveAccounts();
                    System.out.println("Account Deleted Successfully!");
                    return;
                }
            }
            System.out.println("Account Not Found!");
       }
}    
  