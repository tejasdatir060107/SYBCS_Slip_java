/*Design a Super class Customer (name, phone-number). Derive a class Depositor(accno ,  
balance) from Customer. Again, derive a class Borrower (loan-no, loan-amt) from Depositor. Write 
necessary member functions to read and display the details of „n‟customers. */



import java.util.*;

class Customer
{
	String name;
	String phno;
	Scanner sc=new Scanner(System.in);
	void accept()
	{
		System.out.println("enter name of customer:");
		name=sc.next();
		System.out.println("enter phone number:");
		phno=sc.next();
	}
	void disp()
	{
		System.out.println("name of customer:"+name);
		System.out.println("phone number:"+phno);
	}
}
class depositor extends Customer
{
	String acno;
	int bal;
	void accept()
	{
		super.accept();
		System.out.println("enteraccount number :");
		acno=sc.next();
		System.out.println("enter balance:");
		bal=sc.nextInt();
	}
	void disp()
	{
		super.disp();
		System.out.println("account number:"+acno);
		System.out.println("balance:"+bal);
	}
	
}
class borrower extends depositor
{	
	int loanno;
	int lamt;
	void accept()
	{
		super.accept();
		System.out.println("enter loan number :");
		loanno=sc.nextInt();
		System.out.println("enter loan amount:");
		lamt=sc.nextInt();
	}
	void disp()
	{
		super.disp();
		System.out.println("loan number:"+loanno);
		System.out.println("loan amount :"+lamt);
		System.out.println("----------------------------------------------");

	}
	
}
public class slip15q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);

		System.out.println("enter limit:");
		int n=sc.nextInt();
		borrower []ob=new borrower[n];
		for(int i=0;i<n;i++)
		{
			ob[i]=new borrower();
			ob[i].accept();
		}
		for(int i=0;i<n;i++)
		{
			ob[i].disp();
		}
		
	}

}
