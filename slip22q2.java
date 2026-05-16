/*  Write a java program to create a class Employee with data members Emp_id, Name, 
department, date_of_joining and Salary. Write member functions to accept and display 
details of „n‟ employees. (Use array of objects)    */
import java.util.Scanner;

class Employee
{
    int emp_id;
    String name;
    String department;
    String date_of_joining;
    float salary;

    void accept()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee ID : ");
        emp_id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name : ");
        name = sc.nextLine();

        System.out.println("Enter Department : ");
        department = sc.nextLine();

        System.out.println("Enter Date of Joining : ");
        date_of_joining = sc.nextLine();

        System.out.println("Enter Salary : ");
        salary = sc.nextFloat();
    }

    void display()
    {
        System.out.println("\nEmployee Details");
        System.out.println("Employee ID : " + emp_id);
        System.out.println("Name : " + name);
        System.out.println("Department : " + department);
        System.out.println("Date of Joining : " + date_of_joining);
        System.out.println("Salary : " + salary);
    }
}
public class slip22q2
{

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of employees : ");
        int n=sc.nextInt();

        Employee e[]=new Employee[n];

        for(int i=0;i<n;i++)
        {
            e[i]=new Employee();
            e[i].accept();
        }

        for(int i=0;i<n;i++)
        {
            e[i].display();
        }
    }
}