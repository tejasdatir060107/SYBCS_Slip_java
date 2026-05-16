 /*Write a Java program to create a custom exception InvalidSalaryException and throw it if salary is      
less than minimum wage.    */


import java.util.Scanner;

class InvalidSalaryException extends Exception
{
	InvalidSalaryException(String message)
	{
		super(message);
	}
}

class salary
{
	void accept(int sal,int wage) throws InvalidSalaryException
	{
		if(sal<wage)
		{
			throw new InvalidSalaryException("salary is less than minimum wage    :");
		}
		else
		{
			System.out.println("valig salary:");
		}
	}
}

public class slip10q1
{
	public static void main(String[] args)
	{
		
		Scanner sc=new Scanner(System.in);
		salary ob=new salary();
		
		try
		{
			ob.accept(50001, 50000);
		}
		catch( Exception e)
		{
			System.out.println("Exception:"+ e.getMessage());
		}

	}

}
