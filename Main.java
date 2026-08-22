import java.util.ArrayList;
import java.util.Scanner;

// Interface
interface Transaction
{
    void deposit(double amount);
    void withdraw(double amount);
}

// Parent Class
abstract class BankAccount implements Transaction
{
    private String accountHolder;
    private long accountNumber;
    protected double balance;

    BankAccount(String accountHolder, long accountNumber, double balance)
    {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    long getAccountNumber()
    {
        return accountNumber;
    }

    String getAccountHolder()
    {
        return accountHolder;
    }

    void displayAccount()
    {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}
// Child Class 1
class SavingsAccount extends BankAccount
{
    SavingsAccount(String accountHolder, long accountNumber, double balance)
    {
        super(accountHolder, accountNumber, balance);
    }

    @Override
    public void deposit(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Invalid deposit amount.");
        }

        balance = balance + amount;
        System.out.println("Amount deposited successfully.");
    }
    @Override
    public void withdraw(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Invalid withdrawal amount.");
        }

        if(amount > balance)
        {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance = balance - amount;
        System.out.println("Amount withdrawn successfully.");
    }
}


// Child Class 2
class CurrentAccount extends BankAccount
{
    CurrentAccount(String accountHolder, long accountNumber, double balance)
    {
        super(accountHolder, accountNumber, balance);
    }

    @Override
    public void deposit(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Invalid deposit amount.");
        }

        balance = balance + amount;
        System.out.println("Amount deposited successfully.");
    }

    @Override
    public void withdraw(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException("Invalid withdrawal amount.");
        }

        if(amount > balance)
        {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance = balance - amount;
        System.out.println("Amount withdrawn successfully.");
    }
}
// Main Class
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<BankAccount> accounts = new ArrayList<>();

        while(true)
        {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");

            try
            {
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch(choice)
                {
                    case 1:
                        sc.nextLine();
                        System.out.print("Enter Account Holder Name: ");
                        String name1 = sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        long number1 = sc.nextLong();

                        System.out.print("Enter Initial Balance: ");
                        double balance1 = sc.nextDouble();

                        BankAccount savings =
                            new SavingsAccount(name1, number1, balance1);

                        accounts.add(savings);

                        System.out.println("Savings Account created successfully.");

                        break;
                    case 2:
                        sc.nextLine();
                        System.out.print("Enter Account Holder Name: ");
                        String name2 = sc.nextLine();
                        System.out.print("Enter Account Number: ");
                        long number2 = sc.nextLong();
                        System.out.print("Enter Initial Balance: ");
                        double balance2 = sc.nextDouble();
                        BankAccount current =
                            new CurrentAccount(name2, number2, balance2);
                        accounts.add(current);
                        System.out.println("Current Account created successfully.");
                        break;
                    case 3:
                        System.out.print("Enter Account Number: ");
                        long depositNumber = sc.nextLong();
                        boolean depositFound = false;
                        for(BankAccount acc : accounts)
                        {
                            if(acc.getAccountNumber() == depositNumber)
                            {
                                System.out.print("Enter Deposit Amount: ");
                                double amount = sc.nextDouble();
                              acc.deposit(amount);
                                depositFound = true;
                                break;
                            }
                        }
                        if(!depositFound)
                        {
                            System.out.println("Account not found.");
                        }
                        break;
                    case 4:
                        System.out.print("Enter Account Number: ");
                        long withdrawNumber = sc.nextLong();

                        boolean withdrawFound = false;

                        for(BankAccount acc : accounts)
                        {
                            if(acc.getAccountNumber() == withdrawNumber)
                            {
                                System.out.print("Enter Withdraw Amount: ");
                                double amount = sc.nextDouble();
                                acc.withdraw(amount);
                                withdrawFound = true;
                                break;
                            }
                        }
                        if(!withdrawFound)
                        {
                            System.out.println("Account not found.");
                        }
                        break;
                    case 5:
                     if(accounts.isEmpty())
                        {
                            System.out.println("No accounts available.");
                        }
                        else
                        {
                            for(BankAccount acc : accounts)
                            {
                                acc.displayAccount();
                            }
                        }
                        break;
                    case 6:
                        System.out.println(
                            "Thank you for using Bank Management System."
                        );

                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
            catch(IllegalArgumentException e)
            {
                System.out.println("Error: " + e.getMessage());
            }
            catch(Exception e)
            {
                System.out.println("Invalid input. Please enter correct value.");
                sc.nextLine();
            }
        }
    }
}
