/* Write a Java program to throw a user-defined exception when withdrawal amount is greater  
than available balance*/
import java.util.Scanner;

class InsufficientBalanceException extends Exception
{
    InsufficientBalanceException(String msg)
    {
        super(msg);
    }
}

class slip21q1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        double balance, withdraw;

        System.out.println("Enter Balance : ");
        balance = sc.nextDouble();

        System.out.println("Enter Withdrawal Amount : ");
        withdraw = sc.nextDouble();

        try
        {
            if(withdraw > balance)
            {
                throw new InsufficientBalanceException("Withdrawal amount is greater than available balance");
            }
            else
            {
                balance = balance - withdraw;
                System.out.println("Remaining Balance : " + balance);
            }
        }
        catch(InsufficientBalanceException e)
        {
            System.out.println(e.getMessage());
        }
    }
}