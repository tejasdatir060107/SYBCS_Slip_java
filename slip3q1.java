 /*Write a program to accept the array element and display in reverse order.*/
import java.util.*;
public class slip3q1
{

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter limit:");
		int n=sc.nextInt();
		
		int []a=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("reverse oreder:");
		for(int i=n-1;i>=0;i--)
		{
			System.out.print("  "+ a[i]);
		}

		
	}

}
