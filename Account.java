package assignment4;

abstract class BankAccount 
{
    double balance;

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class SavingsAccount extends BankAccount 
{

    void deposit(double amount)
    {
        balance = balance + amount;
    }

    void withdraw(double amount) 
    {
        balance = balance - amount;
    }
}

public class Account 
{
    public static void main(String[] args) 
    {

        SavingsAccount s = new SavingsAccount();
        s.balance = 5000;

        s.deposit(2000);
        System.out.println(s.balance);

        s.withdraw(1000);
        System.out.println(s.balance);
    }
}

