
import java.util.*;
import java.io.*;

abstract class BankAccount {

    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = name;
        this.balance = balance;
    }
 public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountName() {
        return accountHolderName;
    }

    public void setAccountName(String name) {
        this.accountHolderName = name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0 && Double.isFinite(amount)) {
            balance += amount;
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid Amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
        }
    }

    abstract void displayAccountType();

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        displayAccountType();
        System.out.println("--------------------------");
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(int number, String name, double balance) {
        super(number, name, balance);
    }

    @Override
    void displayAccountType() {
        System.out.println("Account Type: Savings Account");
    }
}

public class BankManagement {

    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addAccount() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            for (BankAccount a : accounts) {
                if (a.getAccountNumber() == number) {
                    System.out.println("Account Already Exists!");
                    return;
                }
            }

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = Double.parseDouble(sc.nextLine());

            if (number <= 0 || name.trim().isEmpty()
                    || balance < 0 || !Double.isFinite(balance)) {
                System.out.println("Invalid Account Details!");
                return;
            }

            accounts.add(new SavingsAccount(number, name, balance));
            System.out.println("Account Added Successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input!");
        }
    }

    
    static void viewAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }

        for (BankAccount a : accounts) {
            a.display();
        }
    }

    static BankAccount searchAccount(int number) {
        for (BankAccount a : accounts) {
            if (a.getAccountNumber() == number) {
                return a;
            }
        }
        return null;
    }

    static void updateAccount() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount a = searchAccount(number);

            if (a != null) {
                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                if (name.trim().isEmpty()) {
                    System.out.println("Invalid Name!");
                    return;
                }

                a.setAccountName(name);
                System.out.println("Account Updated Successfully!");
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input!");
        }
    }

    static void deleteAccount() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount a = searchAccount(number);

            if (a != null) {
                accounts.remove(a);
                System.out.println("Account Deleted Successfully!");
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input!");
        }
    }

    static void depositMoney() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount a = searchAccount(number);

            if (a != null) {
                System.out.print("Enter Amount: ");
                double amount = Double.parseDouble(sc.nextLine());
                a.deposit(amount);
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input!");
        }
    }

    static void withdrawMoney() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount a = searchAccount(number);

            if (a != null) {
                System.out.print("Enter Amount: ");
                double amount = Double.parseDouble(sc.nextLine());
                a.withdraw(amount);
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input!");
        }
    }

   
    public static void main(String[] args) {

        int choice = 0;

        System.out.println("================================");
        System.out.println(" BANK ACCOUNT MANAGEMENT SYSTEM");
        System.out.println("================================");

        while (choice != 8) {

            System.out.println("\n1. Add Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Update Account");
            System.out.println("5. Delete Account");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. Exit");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addAccount();
                        break;

                    case 2:
                        viewAccounts();
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        int number = Integer.parseInt(sc.nextLine());

                        BankAccount a = searchAccount(number);

                        if (a != null) {
                            a.display();
                        } else {
                            System.out.println("Account Not Found!");
                        }
                        break;

                    case 4:
                        updateAccount();
                        break;

                    case 5:
                        deleteAccount();
                        break;

                    case 6:
                        depositMoney();
                        break;

                    case 7:
                        withdrawMoney();
                        break;

                    case 8:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please Enter Valid Input!");
            }
        }

        sc.close();
}
}
