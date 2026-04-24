package inheritance;

public class Car extends Vehicle {
int i=30;
	
	public void demo()
	{
		int i=40;
		System.out.println("local i of demo: "+i);
		System.out.println("global i of same class: "+this.i);
		System.out.println("global i of parent class: "+super.i);
		test();
		super.test();
	}
	
	public void test()
	{
		System.out.println("test method of child class");
	}


}
