 /*Create an employee class(id,name,deptname,salary). Define a default and parameterized              
constructor. Use „this‟ keyword to initialize instance variables. Keep a count of objects  
created.Create  objects using parameterized constructor and display the object count after 
each object is  created.(Use static member and method). Also display the contents of each 
object.       */
class Employee
{
    int id;
    String name;
    String deptname;
    double salary;

    static int count = 0;

    Employee()
    {
        id = 0;
        name = "Not Assigned";
        deptname = "Not Assigned";
        salary = 0.0;
    }

    Employee(int id, String name, String deptname, double salary)
    {
        this.id = id;
        this.name = name;
        this.deptname = deptname;
        this.salary = salary;

        count++;

        System.out.println("Object Created Successfully!");
        System.out.println("Total Objects Created = " + count);
        System.out.println();
    }

    static void displayCount()
    {
        System.out.println("Total Employee Objects = " + count);
    }

    void display()
    {
        System.out.println("Employee ID    : " + id);
        System.out.println("Employee Name  : " + name);
        System.out.println("Department     : " + deptname);
        System.out.println("Salary         : " + salary);
        System.out.println();
    }
}


public class slip1q2 {

    public static void main(String args[])
    {
        Employee e1 = new Employee(101, "Tejas", "IT", 50000);
        Employee e2 = new Employee(102, "Rahul", "HR", 45000);
        Employee e3 = new Employee(103, "Nikhil", "Finance", 60000);

        e1.display();
        e2.display();
        e3.display();

        Employee.displayCount();
    }
}