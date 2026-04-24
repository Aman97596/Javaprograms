package Constructor;

public class Fruit {
String name;
int price;
double weight;
Fruit()
{	
}
Fruit(String name)
{
	this.name=name;
}
Fruit(String name, int price)
{
	this.name=name;
	this.price=price;
}
Fruit(String name, int price, double weight)
{
	this.name=name;
	this.price=price;
	this.weight=weight;
}

public void displayFruit()
{
	System.out.println("Name is: "+this.name);
	System.out.println("price is: "+this.price);
	System.out.println("weight is: "+this.weight);
	System.out.println("====================");
}

}
