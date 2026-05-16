 /*Write a menu-driven program to perform file operations: 
                    i) Create file 
                    j) Write data 
                    k) Read data 
                    l) Exit */

import java.io.File;
import java.io.FileWriter;
import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;



public class slip6q2
{

	public static void main(String[] args) throws Exception
	{
		Scanner sc=new Scanner(System.in);
		
		int ch;
		String fname;
		
		do
		{
			System.out.println("\nmenu \n1-create\n2-write data\n3-read data\n4-exit");
			System.out.println("enter choice:");
			ch=sc.nextInt();
			
			switch(ch)
			{
				case 1:
					System.out.println("enter file name:");
					fname=sc.next();
					
					File f=new File(fname);
					if(f.createNewFile())
					{
						System.out.println("create succesfully....");
					}
					else
					{
						System.out.println("file already exits....");
					}
					break;
				case 2:
					System.out.println("enter file name:");
					fname=sc.next();
					
					System.out.println("enter data :");
					sc.nextLine();
					String data=sc.nextLine();
					
					FileWriter fw= new FileWriter(fname);
					fw.write(data);
					fw.close();
					break;
					
					
				case 3:
					System.out.println("enter file name:");
					fname=sc.next();
					
					FileReader fr=new FileReader(fname);
					BufferedReader br=new BufferedReader(fr);
					
					String line;
					if((line=br.readLine())!=null)
					{
						System.out.println(line);
					}
					br.close();
				
					 break;
					
					
				case 4:
					
					System.out.println("exiting program");
					System.exit(0);
					break;
					
				default :
					System.out.println("invalid choice:");		
			}
		}while(ch!=5);

	}

}
