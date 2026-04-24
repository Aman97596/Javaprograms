package inheritance;

public class Vehicle {
int i=10;
	
	public void test()
	{
		System.out.println("==================");
		int i=20;
		System.out.println("local i is: "+i);
		System.out.println("global i is: "+this.i);
		
	}


}
