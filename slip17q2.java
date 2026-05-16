/*Write a program to create parent class College(cno, cname, caddr) and derived class 
Department(dno, dname) from College. Write a necessary methods to display College details. */
import java.util.Scanner;

class College
{
    int cno;
    String cname, caddr;

    void acceptCollege()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter College No : ");
        cno = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter College Name : ");
        cname = sc.nextLine();

        System.out.println("Enter College Address : ");
        caddr = sc.nextLine();
    }
}

class Department extends College
{
    int dno;
    String dname;

    void acceptDepartment()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Department No : ");
        dno = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Department Name : ");
        dname = sc.nextLine();
    }

    void display()
    {
        System.out.println("\nCollege Details");
        System.out.println("College No : " + cno);
        System.out.println("College Name : " + cname);
        System.out.println("College Address : " + caddr);

        System.out.println("Department No : " + dno);
        System.out.println("Department Name : " + dname);
    }

    public static void main(String args[])
    {
        Department d = new Department();

        d.acceptCollege();
        d.acceptDepartment();

        d.display();
    }
}