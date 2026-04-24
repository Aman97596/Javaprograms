package Constructor;

public class Vehicle {
	String name;
	int price;
	double speed;
	String color;
	Vehicle()
	{
		System.out.println("Vehicle is created");
		
	}
	Vehicle(String name)
	{
		this();
		this.name=name;
	}
	Vehicle(String name,int price)
	{
		this(name);
		this.price=price;
	}
	Vehicle(String name,int price,double speed)
	{
		this(name,price);
		this.speed=speed;
	}
	Vehicle(String name,int price,double speed,String color)
	{
		this(name,price,speed);
		this.color=color;
		
	}
	public  void displayVehicle()
	{
		System.out.println("Name is:" + this.name);
		System.out.println("price is:" + this.price);
		System.out.println(" speed is:" + this.speed);
		System.out.println("color is :" + this.color);
}
}