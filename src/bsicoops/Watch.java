package bsicoops;

public class Watch {
	String name;
	String color;
	int price;
	Watch(String n, String c, int p)
	{
		name=n;
		color=c;
		price=p;
	}
	public  void displayWatch()
	{
		System.out.println("Name is:" + name);
		System.out.println("color is:" + color);
		System.out.println("price is:" + price);
}
}

