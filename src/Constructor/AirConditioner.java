package Constructor;

public class AirConditioner {
	String name;
	int price;
	int model;
	AirConditioner()
	{
		System.out.println("AirConditioner is created");
		
	}
	AirConditioner(String name)
	{
		this();
		this.name=name;
	}
	AirConditioner(String name,int price)
	{
		this(name);
		this.price=price;
	}
	
	AirConditioner(String name,int price,int model)
	{
		this(name,price);
		this.model=model;
		
	}
	public  void displayAirConditioner()
	{
		System.out.println("Name is:" + this.name);
		System.out.println("price is:" + this.price);
		System.out.println("model is :" + this.model);
}
}




