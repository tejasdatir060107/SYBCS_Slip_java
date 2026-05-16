
  /*  Write a Java program to copy contents of one file to another file.                      [10 Marks] 
*/
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;
public class slip22q1 {

	public static void main(String[] args) throws Exception
	{
		
		FileReader fr= new FileReader("source.java");
		FileWriter fw=new FileWriter("destination.txt");
		
		int ch;
		while((ch=fr.read())!=-1)
		{
			fw.write(ch);
		}
		fr.close();
		fw.close();

	}

	
}
