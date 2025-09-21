
import java.util.Scanner;

class task3 {
    private double balance;

    public task3(double initialBalance)
    
    {
        this.balance = initialBalance;
    }

    public void checkBalance() 
    {
        System.out.println("Current balance: " + balance);
    }

    public void deposit(double amount) 
    
    {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
            checkBalance();
        } 
        else
        
        {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount)
     {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn amount: " + amount);
            checkBalance();
        } 
        
        else
         {
            System.out.println("Invalid withdrawal amount");
        }
    }
}

public class atminterface {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        task3 atm = new task3(1000);

        while (true) {
            System.out.println("\nWelcome client");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = obj.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmt = obj.nextDouble();
                    atm.deposit(depositAmt);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = obj.nextDouble();
                    atm.withdraw(withdrawAmt);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    obj.close();
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}

