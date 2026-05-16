/*Create a class Sphere, to calculate the volume and surface area of sphere. (Hint : Surface 
area=4*3.14(r*r), Volume=(4/3)3.14(r*r*r))               */
import java.util.Scanner;

public class slip15q1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        float r, area, volume;

        System.out.println("Enter radius : ");
        r = sc.nextFloat();

        area = 4 * 3.14f * r * r;
        volume = (4.0f / 3.0f) * 3.14f * r * r * r;

        System.out.println("Surface Area = " + area);
        System.out.println("Volume = " + volume);
    }
}