/*Q 1) Write a Java program to store bank transaction details (deposit/withdraw) into a file.                                                                         
*/


import java.io.*;
import java.util.*;


   
public class slip12q1
{
		// TODO Auto-generated method stub
		 public static void main(String args[]) throws Exception
		    {
		        Scanner sc = new Scanner(System.in);

		        FileWriter fw = new FileWriter("transaction.txt"); 

		        System.out.print("Enter number of transactions: ");
		        int n = sc.nextInt();
		        for(int i=1;i<=n;i++)
		        {
		        	System.out.println("transiction : "+i);
		        	System.out.println("enter type (deposite/withdrwal):");
		        	String  typee=sc.next();
		        	System.out.println("enter amount:");
		        	int amt=sc.nextInt();
		        	fw.write(typee+" "+amt+" ");
		        	

		        }
		      fw.close();  	
		        
		    }

}
