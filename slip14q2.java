/* Write a program to create a class Customer(custno,custname,contactnumber,custaddr). Write       
a method to accept and display the details.. */


import java.util.*;
class customer
{
	int cno;
	String cname;
	String cnumber;
	String caddr;
	
	Scanner sc=new Scanner(System.in);
	void accept()
	{
		System.out.println("enter customer number:");
		cno=sc.nextInt();
		System.out.println("enter customer name:");
		cname=sc.next();
		System.out.println("enter contact number:");
		cnumber=sc.next();
		System.out.println("enter customer address:");
		caddr=sc.next();
	}
	void disp()
	{
		System.out.println("customer detail:------------- ");
		System.out.println("customer number:"+cno);
		System.out.println("customer name:"+cname);
		System.out.println("customer contact number:"+cnumber);
		System.out.println("customer number:"+caddr);
	}
}
public class slip14q2
{
	public static void main(String[] args)
	{
		customer c =new customer();
		c.accept();
		c.disp();
	}

}
