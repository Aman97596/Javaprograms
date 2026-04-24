package Constructor;

public class FruitDriver {
	public static void main(String[] args) 
	{
		Fruit f1=new Fruit("Mango", 130, 2.6);
		f1.displayFruit();
		Fruit f2=new Fruit("Apple", 140, 4.6);
		f2.displayFruit();
		
		Fruit f3=new Fruit();
		f3.displayFruit();
		
		Fruit f4=new Fruit("Orange");
		f4.displayFruit();
		
		Fruit f5=new Fruit("Orange", 80);
		f5.displayFruit();
	}

}
