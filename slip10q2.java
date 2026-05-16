/*Write a program to  create a class product(product_id, product_name, product_cost, 
product_quantity) define a default and parameterized constructor. Create objects of class 
product and display the contents of each object and Also display the object count */

class Product
{
    int product_id;
    String product_name;
    double product_cost;
    int product_quantity;

    static int count = 0;

    Product()
    {
        product_id = 0;
        product_name = "Not Available";
        product_cost = 0.0;
        product_quantity = 0;
        count++;
    }

    Product(int id, String name, double cost, int quantity)
    {
        product_id = id;
        product_name = name;
        product_cost = cost;
        product_quantity = quantity;
        count++;
    }

    void display()
    {
        System.out.println("Product ID : " + product_id);
        System.out.println("Product Name : " + product_name);
        System.out.println("Product Cost : " + product_cost);
        System.out.println("Product Quantity : " + product_quantity);
        System.out.println();
    }
}
public class slip10q2
{
   public static void main(String args[])
    {
        Product p1 = new Product();
        Product p2 = new Product(101, "Laptop", 55000, 2);
        Product p3 = new Product(102, "Mouse", 800, 5);

        System.out.println("Product 1 Details");
        p1.display();

        System.out.println("Product 2 Details");
        p2.display();

        System.out.println("Product 3 Details");
        p3.display();

        System.out.println("Total Objects Created : " + Product.count);
    }
}

