package inheritance;

public class B extends A {
int j=30;
	
	public void demo()
	{
		int x=34;
		System.out.println("demo method of class B");
		System.out.println("the sum of i and j: "+(i+j));
		System.out.println("i from parent is: "+i);
		System.out.println("j from child is: "+j);
		System.out.println("x from demo is: "+x);
		super.test();
	}

}
