
/*Write a menu driven program to perform the following operations 
                 i. Calculate the volume of cylinder. (hint : Volume: π × r² × h) 
                ii. Find the factorial of given number. 
               iii. Check the number is Armstrong or not. 
               iv. Exit            */
import java.util.*;
public class slip2q1 {

	public static void main(String[] args) 
	{
			Scanner sc = new Scanner(System.in);
			
			int ch;
			
			do
			{
			System.out.println("1-volume of cylinder\n2-factorial\n3-armstrong\n4-exit");
			System.out.println("enter choice");
			 ch=sc.nextInt();
			 switch(ch)
			 {
			 	case 1: System.out.println("enter radius and height:");
			 			double r=sc.nextDouble();
			 			double h=sc.nextDouble();
			 			System.out.println("volume of cylinder:"+ 3.14*r*r*h);
			 	break;
			 	
			 	case 2:
			 		int sum=1,n;
			 		System.out.println("enter number :");
			 			n=sc.nextInt();
			 			for(int i=1;i<=n;i++)
			 			{
			 				sum=sum*i;
			 			}
			 			
			 			System.out.println("factorial of number:"+ sum  );
			 	break;
			 	
			 	case 3:
			 		System.out.println("enter number :");
			 		int o=sc.nextInt();
			 		int temp=o, s=0;
			 		while(temp!=0)
			 		{
			 			int d=temp%10;
			 			s=s+d*d*d;
			 			temp=temp/10;
			 		}
			 		if(s==o)
			 		{
				 		System.out.println(" number is armstong:");
			 		}
			 		else
				 		System.out.println("number is not armstrong:");
			 	break;
			 }
			}while(ch!=4);

	}
}



