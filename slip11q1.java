/*Q 1) Write a Java program to store student details (roll no, name, marks) in a file and display them.  
*/

import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class slip11q1
{
	public static void main(String[] args) throws Exception
	{
		
		Scanner sc=new Scanner(System.in);
		
		FileWriter fw=new FileWriter("source.txt");
		System.out.println("enter limit:");
		int n=sc.nextInt();
		int roll,mark;
		String name;
		for(int i=0;i<n;i++)
		{
			System.out.println("enter rollno: ");
			roll=sc.nextInt();
			System.out.println("enter mark: ");
			mark=sc.nextInt();
			System.out.println("enter name: ");
			name=sc.next();
			fw.write(roll +" "+mark+" "+name +"\n");			
			                                          
		}
		fw.close();
		
		
		FileReader fr= new FileReader("source.txt");
		BufferedReader br = new BufferedReader(fr);
		String Line;
		
		while((Line=br.readLine())!=null)
		{
			System.out.println(Line);
		}
		br.close();
		
		
		
              
	}

}
