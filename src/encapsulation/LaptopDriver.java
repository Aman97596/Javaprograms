package encapsulation;

public class LaptopDriver {
	public static void main(String[] args)
	{
		Laptop E1=new Laptop ();
		E1.setName("Dell");
		System.out.println(E1.getName());
		E1.setPrice(23000);
		System.out.println(E1.getPrice());
	}


}
