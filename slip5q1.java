/*  Write a java program accept input from the user  addition of two matrices*/
import java.util.*;
public class slip5q1
{

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of rows:");
		int r=sc.nextInt();
		System.out.println("enter number of cols:");
		int c=sc.nextInt();


		
		int [][]a=new int[r][c];
		int [][]b=new int[r][c];
		int [][]sum=new int[r][c];

		System.out.println("enter matrix 1:");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("enter matrix 2:");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				b[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				sum[i][j]=a[i][j]+b[i][j];
			}
		}
		
		System.out.println("sumfof matrix :");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print("\t"+sum[i][j]);
			}
			System.out.print("\n");
		}

		
	}

}
