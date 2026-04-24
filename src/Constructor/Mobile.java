package Constructor;

public class Mobile {
	String name;
	int price;
	String color;
	Mobile()
	{
		System.out.println("Mobile is created");
		
	}
	Mobile(String name)
	{
		this();
		this.name=name;
	}
	Mobile(String name,int price)
	{
		this(name);
		this.price=price;
	}
	
	Mobile(String name,int price,String color)
	{
		this(name,price);
		this.color=color;
		
	}
	public  void displayMobile()
	{
		System.out.println("Name is:" + this.name);
		System.out.println("price is:" + this.price);
		System.out.println("color is :" + this.color);
}
}


