
 /* Write a program for multilevel inheritance such that country is inherited from continent. State 
is inherited from country. Display the place, state, country and continent.*/

import java.util.*;
class continent
{
	String cont="asia";
}
class country extends continent
{
	String count="india";
}
class state extends country
{
	String stat="maharashtra";
	String place="shrirampur";
	void disp()
	{
	System.out.println("continent: "+cont);
	System.out.println("country: "+count);
	System.out.println("state: "+stat);
	System.out.println("place: "+place);
	}

}

public class slip20q1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			state ob=new state();
			ob.disp();
	}

}
