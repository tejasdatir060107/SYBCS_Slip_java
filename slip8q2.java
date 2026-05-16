
/*Define an interface “Operation” which has methods area(),volume().Define a constant PI 
having a value 3.142.Create a class cylinder which implements this interface (members – 
radius, height) Create one object and calculate the area and volume*/



interface Operation
{
	float area(float radius,float height);
	float volume(float radius,float height);
	float PI=(float)3.14;
}
class Cylinder implements Operation
{
	public float area(float radius,float height)
	{
		return 2*PI*radius*(radius+height);
	}
	public float volume(float radius,float height)
	{
		return PI*radius*radius*height;
	}
}


public class slip8q2 {

	public static void main(String[] args) {
		
		Cylinder ob=new Cylinder();
		System.out.println("area"+ ob.area(3,5));
		System.out.println("volume"+ ob.volume(3,5));
		
	}

}
