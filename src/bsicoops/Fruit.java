package bsicoops;

public class Fruit {
	String name;
	int price;
	double weight;
	Fruit(String name,int price,double weight)
	{
		this.name=name;
		this.price=price;
		this.weight=weight;
		
	
}
public void displayFruit()
{ System.out.println("Name is :" +this.name);
  System.out.println("Price is :" +this.price);
  System.out.println("Weight is :" +this.weight);
}
}