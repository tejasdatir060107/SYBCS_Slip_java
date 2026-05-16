 /*Write a program to accept n names of country and display them in descending order.      */
import java.util.*;
public class slip4q1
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
		System.out.print("reverse oreder:");
		for(int i=n-1;i>=0;i--)
		{
			System.out.print("  "+ a[i]);
		}
	}
}
