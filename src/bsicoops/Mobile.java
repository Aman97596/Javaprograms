package bsicoops;

public class Mobile {
	String name;
	int price;
	Mobile(String n, int p)
	{
		name=n;
		price=p;
	}
	public void displayMobile()
	{
		System.out.println("Name is: "+name);
		System.out.println("price is: "+price);
		System.out.println("==================");
	}

}
