/*Write program to define class Person with data member as Personname,Aadharno, Panno. 
Accept information for 5 objects and display appropriate information (use this keyword). */

import java.util.Scanner;

class Person
{
    String personname;
    String aadharno;
    String panno;

    Person(String personname, String aadharno, String panno)
    {
        this.personname = personname;
        this.aadharno = aadharno;
        this.panno = panno;
    }

    void display()
    {
        System.out.println("Person Name : " + personname);
        System.out.println("Aadhar No   : " + aadharno);
        System.out.println("PAN No      : " + panno);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Person p[] = new Person[5];

        for(int i = 0; i < 5; i++)
        {
            System.out.println("Enter Person Name : ");
            String name = sc.nextLine();

            System.out.println("Enter Aadhar No : ");
            String aadhar = sc.nextLine();

            System.out.println("Enter PAN No : ");
            String pan = sc.nextLine();

            p[i] = new Person(name, aadhar, pan);
        }

        System.out.println("\nPerson Information");

        for(int i = 0; i < 5; i++)
        {
            p[i].display();
            System.out.println();
        }
    }
}