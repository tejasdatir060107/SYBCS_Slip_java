/*Write a Java program to create a user-defined exception InvalidAgeException. 
          Throw this exception if age is less than 18 and display a suitable message.*/



import java.util.Scanner;

class invalidageexception extends Exception
{
	invalidageexception(String message)
	{
		super(message);
	}
}

class agecheak
{
	void checka(int age) throws invalidageexception
	{
		if(age<18)
		{
			throw new invalidageexception("age is less than 18:");
		}
		else
		{
			System.out.println("valid age:");
		}
	}
}






public class slip9q1 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		agecheak ob=new agecheak();
		try
		{
			ob.checka(17);
		}
		catch(invalidageexception e)
		{
			System.out.println("exeption: "+e.getLocalizedMessage());
		}
	}

}
