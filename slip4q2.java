/*Create four member variables for Customer class. Assign public, private, protected and default 
access modifiers respectively to these variables. Try to access these variables from other classes 
(Same package and Different package)   */

package pack1;

public class Customer
{
    public int id = 101;              // public variable
    private String name = "Tejas";    // private variable
    protected String city = "Mumbai"; // protected variable
    double balance = 5000.0;          // default variable
}

public class SamePackage
{
    public static void main(String args[])
    {
        Customer c = new Customer();

        System.out.println("Public Variable : " + c.id);

        // private variable cannot be accessed
        // System.out.println("Private Variable : " + c.name);

        System.out.println("Protected Variable : " + c.city);

        System.out.println("Default Variable : " + c.balance);
    }
}


// differet package ahe ha 
/*package pack2;

import pack1.Customer;

public class DifferentPackage extends Customer
{
    public static void main(String args[])
    {
        DifferentPackage d = new DifferentPackage();

        System.out.println("Public Variable : " + d.id);

        System.out.println("Protected Variable : " + d.city);

        // default variable cannot be accessed
        // System.out.println("Default Variable : " + d.balance);

        // private variable cannot be accessed
        // System.out.println("Private Variable : " + d.name);
    }
}
    */