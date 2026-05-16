/*Define an abstract class Staff with protected members id and name. Define a parameterized 
constructor. Define one subclass OfficeStaff with member department. Create n objects of 
OfficeStaff and display all details.   */





import java.util.Scanner;

abstract class staff
{
	protected int id;
	protected String name;
	
	staff(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	abstract void disp();
	
}
  class OfficeStaff extends staff
 {
	 public String dept;
	 OfficeStaff(int id, String name,String dept)
	 {
		 super(id,name);
		 this.dept=dept;
	 }
	 void disp()
	 {
		 	System.out.println("id:"+id);
		 	System.out.println("name:"+name);
			System.out.println("dept:"+dept);
	 }	 
 }



public class slip21q2 {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n,id;
		String name,dept;
		System.out.println("enter limit:");
		n=sc.nextInt();
		OfficeStaff []ob=new OfficeStaff[n];
		for(int i=0;i<n;i++)
		{
			System.out.println("enter id:");
			id=sc.nextInt();
			System.out.println("enter name:");
			name=sc.next();
			System.out.println("enter dept:");
			dept=sc.next();
			ob[i]=new OfficeStaff(id,name,dept);
		}
		for(int i=0;i<n;i++)
		{
			ob[i].disp();
		}

	}

}
