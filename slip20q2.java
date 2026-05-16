/*  Design a Base class Customer (name, phone-number). Derive a class Depositor (accno, 
balance) from Customer. Again, derive a class Borrower (loan-no, loan-amt) from 
Depositor. Write necessary member functions to read and display the details of „n‟ 
customers.  */

import java.util.Scanner;

class Customer
{
    int custno;
    String custname;
    String contactnumber;
    String custaddr;

    void accept()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer Number : ");
        custno = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Customer Name : ");
        custname = sc.nextLine();

        System.out.println("Enter Contact Number : ");
        contactnumber = sc.nextLine();

        System.out.println("Enter Customer Address : ");
        custaddr = sc.nextLine();
    }

    void display()
    {
        System.out.println("\nCustomer Details");
        System.out.println("Customer Number : " + custno);
        System.out.println("Customer Name : " + custname);
        System.out.println("Contact Number : " + contactnumber);
        System.out.println("Customer Address : " + custaddr);
    }

    public static void main(String args[])
    {
        Customer c = new Customer();

        c.accept();
        c.display();
    }
}