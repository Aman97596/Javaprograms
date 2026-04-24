package bsicoops;

public class Dog {
	String name;
	String color;
	int height;
	Dog(String n, String c, int h)
	{
		name=n;
		color=c;
		height=h;
	}
	public  void displayDog()
	{
		System.out.println("Name is:" + name);
		System.out.println("color is:" + color);
		System.out.println("Height is:" + height);
	}
	

}
