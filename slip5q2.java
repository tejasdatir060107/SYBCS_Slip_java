/*  Write a package for String operation which has two classes Con and Comp. Con class has 
to concatenates two strings and comp class compares two strings. Also display proper 
message on execution    */
 class Comparee
{
	void compare(String s1,String s2)
	{
		if(s1.equals(s2))
		{
			System.out.println("string are equal:");
		}
		else
		{
			System.out.println("string are not equal:");	
		}
	}
	
}
 class Concatee
{
    public void concat(String s1, String s2)
    {
        String result = s1 + s2;
        System.out.println("Concatenated String: " + result);
    }
}
public class slip5q2 {

	public static void main(String[] args) {
		
		Concatee c=new Concatee();
		Comparee c1=new Comparee();
		c.concat("hello","world");
		c1.compare("hello","hello");
	}

}
