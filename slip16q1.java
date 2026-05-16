/*Write a Program to print all Prime numbers in an array of „n‟ elements. (use command line arguments). */


public class slip16q1 {

	public static void main(String[] args) {
		
		for(int i=0;i<args.length;i++)
		{
			int n=Integer.parseInt(args[i]);
			
			int count=0;
			
			for(int j=1;j<=n;j++)
			{
				if(n%j==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.print(" "+n);
			}
		}
	}

}
