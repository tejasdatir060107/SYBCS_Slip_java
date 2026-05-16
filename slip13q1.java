/*Write a Program to print all odd numbers in an array of „n‟ elements. (use command line arguments).  */

public class slip13q1 {

	public static void main(String[] args) {
		
		for(int i=0;i<args.length;i++)
		{
			int n=Integer.parseInt(args[i]);
			
			if(n%2!=0)
			{
				System.out.print(" "+ n);
			}
		}
	}

}
