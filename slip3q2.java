/*  Define Student class(roll_no, name, percentage) to create n objects of the Student class. Accept 
details from the user for each object. Define a static method “sortStudent” which sorts the array on 
the basis of percentage.*/
import java.util.*;

 class student
{
	int rno;
	String name;
	float per;
	
	
	student(int rno,String name,float per)
	{
		this.rno=rno;
		this.name=name;
		this.per=per;
		
	}
	
	static void sorts(student s[])
	{
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(s[i].per < s[j].per)
				{
					student temp=s[i];
					s[i]=s[j];
					s[j]=temp;
				}
			}
		}
	}
	
	void disp()
	{
		System.out.println("rno="+rno);
		System.out.println("name="+name);
		System.out.println("per="+per);
	}
}
 
public class slip3q2
{
	public static void main(String[] args)
	{
		student []s=new student[3];
		Scanner sc=new Scanner(System.in);
		
		for(int i=0;i<3;i++)
		{
			System.out.println("enter rno:");
			int rno=sc.nextInt();
			System.out.println("enter name :");
			String name=sc.next();
			System.out.println("enter percentage :");
			float per=sc.nextFloat();
			
			
			 s[i]=new student(rno,name,per);
		}
		student.sorts(s);
		System.out.println("student sorted by percentage order:");
		for(int i=0;i<3;i++)
		{
			s[i].disp();
		}
		
	}

}
