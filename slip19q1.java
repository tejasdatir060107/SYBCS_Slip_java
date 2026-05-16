/* Write a program to accept „n‟ name of cities from the user and sort them in ascending 
order.*/
import java.util.*;
public class slip19q1
{

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter limit:");
		int n=sc.nextInt();
		
		String []a=new String[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.next();
		}
		
		Arrays.sort(a);
		System.out.print("ascending  order:");
		for(int i=0;i<n;i++)
		{
			System.out.print("  "+ a[i]);
		}

		
	}

}
