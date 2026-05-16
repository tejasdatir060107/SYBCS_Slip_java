/*  Write a java program to accept 5 numbers using command line arguments sort and  
  display them. */
import java.util.*;
import java.io.*;
public class slip2q2 {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		int a[]=new int[5];
		for(int i=0;i<5;i++)
		{	
			a[i]=Integer.parseInt(args[i]);
		}
		Arrays.sort(a);
		System.out.println(" After sorted:");
		for(int i=0;i<5;i++)
		{
			System.out.println(a[i]+" ");
		}
	}

}