/*Create an abstract class “order” having members id,description.Create two subclasses 
“Purchase Order” and “Sales Order” having members customer name and Vendor name 
respectively.Define methods accept and display in all cases. Create 3 objects each of 
Purchase Order and Sales Order and accept and display details.    */

import java.util.Scanner;

abstract class order
{
	int id;
	String desc;
	abstract void accept();
	abstract void disp();
}
class purchaseorder extends order
{
	Scanner sc=new Scanner(System.in);
	String cname;
	void accept()
	{
		System.out.println("enter id: ");
		id=sc.nextInt();
		System.out.println("enter description: ");
		desc=sc.next();
		System.out.println("enter customer name: ");
		cname=sc.next();
	}
	void disp()
	{
		System.out.println("id :"+id);
		System.out.println("description:"+desc);
		System.out.println("customer name:"+cname);
		System.out.println("--------------------------------------------");
	}
}
class salesorder extends order
{
	Scanner sc=new Scanner(System.in);
	String vname;
	void accept()
	{
		System.out.println("enter id: ");
		id=sc.nextInt();
		System.out.println("enter description: ");
		desc=sc.next();
		System.out.println("enter vendor name: ");
		vname=sc.next();
	}
	void disp()
	{
		System.out.println("id :"+id);
		System.out.println("description:"+desc);
		System.out.println("vendor name:"+vname);
		System.out.println("--------------------------------------------");

	}
}


public class slip9q2 {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		purchaseorder []p=new purchaseorder[3];
		salesorder []s=new salesorder[3];
		
		System.out.println("enter purchaseorder detail:");
		for(int i=0;i<3;i++)
		{
			p[i]=new purchaseorder();
			p[i].accept();
		}
		System.out.println("enter saleseorder detail:");
		for(int i=0;i<3;i++)
		{
			s[i]=new salesorder();
			s[i].accept();
		}
		System.out.println("purchase order detail....");

		for(int i=0;i<3;i++)
		{
			p[i].disp();
		}
		System.out.println("sales order detail....");

		for(int i=0;i<3;i++)
		{
			s[i].disp();
		}
		
		
	}

}
