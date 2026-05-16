/*Define a Item class (item_number, item_name, item_price). Define a default and 
parameterized constructor. Keep a count of objects created. Create objects using 
parameterized constructor and display the object count after each object is created.(Use 
static member and method). Also display the contents of each object. */

class Item
{
    int item_number;
    String item_name;
    float item_price;

    static int count = 0;

    Item()
    {
        item_number = 0;
        item_name = " ";
        item_price = 0;
    }

    Item(int item_number, String item_name, float item_price)
    {
        this.item_number = item_number;
        this.item_name = item_name;
        this.item_price = item_price;

        count++;
    }

    static void objectCount()
    {
        System.out.println("Object Count : " + count);
    }

    void display()
    {
        System.out.println("Item Number : " + item_number);
        System.out.println("Item Name : " + item_name);
        System.out.println("Item Price : " + item_price);
    }

    public static void main(String args[])
    {
        Item i1 = new Item(101, "Pen", 20);
        i1.display();
        Item.objectCount();

        System.out.println();

        Item i2 = new Item(102, "Book", 150);
        i2.display();
        Item.objectCount();

        System.out.println();

        Item i3 = new Item(103, "Bag", 500);
        i3.display();
        Item.objectCount();
    }
}