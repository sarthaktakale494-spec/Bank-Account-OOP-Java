import java.util.Scanner;
class BankAccount{
    private String accountHolder;
    private long accountNumber;
    private double balance;
    BankAccount(String accountHolder, long accountNumber, double balance){
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
            System.out.println("Amount Deposited Succesfully.");
        }
        else{
            System.out.println("Invalid Deposit amount.");
        }
    }
    void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
            System.out.println("Amount Withdraw Succesfully.");
        }
        else{
            System.out.println("Invalid amount or insufficient balance.");
        }
    }
    void displayAccount(){
        System.out.println("\n-----Account Details------");
        System.out.println("Account Holder:" + accountHolder);
        System.out.println("Account Number:" + accountNumber);
        System.out.println("Balance:" +balance);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Account Holder Name:");
        String name=sc.nextLine();
        System.out.print("Enter Account Number:");
        long number=sc.nextLong();
        System.out.print("Enter Initial Balance:");
        double balance=sc.nextDouble();
        BankAccount account=new BankAccount(name,number,balance);
        System.out.print("Enter Deposit Amount:");
        double depositamount=sc.nextDouble();
        account.deposit(depositamount);
        System.out.print("Enter withdraw Amount:");
        double withdrawAmount=sc.nextDouble();
        account.withdraw(withdrawAmount);
        account.displayAccount();
        sc.close();
    }
}