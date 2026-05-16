/*  Q 1) Write a program to calculate perimeter and area of rectangle. 
    (hint : area = length * breadth , perimeter=2*(length+breadth))*/

import java.util.*;
import java.util.Scanner;



public class slip1q1 {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter lenght of rectngle:");
		double l=sc.nextDouble();
		System.out.println("enter breadth of rectengle: ");
		double b=sc.nextDouble();
		System.out.println("area of rectangle of:" + (2*(l+b)));
		System.out.println("perimeter of rectangle:" + (l*b));
		
	}
	
}
