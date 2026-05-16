/* Write a Java program to throw a user-defined exception when withdrawal amount is greater  
than available balance.  */


import java.util.*;
class insufficientbalanceexception extends Exception
{
	insufficientbalanceexception(String message)
	{
		super(message);
	}
}

class bankaccount
{
	double balance;
	bankaccount(double balance)
	{
		this.balance=balance;
	}
	
	void withdrwal(double amount) throws insufficientbalanceexception
	{
		if(amount>balance)
		{
			throw new insufficientbalanceexception("withdraw amount is greater than avb bal:");
		}
		else
		{
			System.out.println("withdrwal success:");
		}
	}
}


public class slip7q1 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		bankaccount ob=new bankaccount(20000);
		
		try
		{
			ob.withdrwal(55000);
		}
		catch(insufficientbalanceexception e)
		{
			System.out.println("exeption:"+e.getMessage());
		}
	}

}
