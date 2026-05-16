/* 
Write a program to display the following layout output      

button1   button2  button3
button4   button5  button6

*/
import javax.swing.*;

import java.awt.GridLayout;


public class slip13q2
{

	public static void main(String[] args)
	{
		JFrame f=new JFrame();
		
		f.setLayout(new GridLayout(2,3));
		
		JButton d1=new JButton("button1");
		JButton d2=new JButton("button 2");
		JButton d3=new JButton("button 3");
		JButton d4=new JButton("button 4");
		JButton d5=new JButton("button 5");
		JButton d6=new JButton("button 6");
		f.add(d1);
		f.add(d2);
		f.add(d3);
		f.add(d4);
		f.add(d5);
		f.add(d6);
		
		f.setSize(400,300);
		f.setVisible(true);
		


	}

}
