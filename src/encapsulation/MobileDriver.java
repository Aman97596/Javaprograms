package encapsulation;

public class MobileDriver {
	public static void main(String[] args)
	{
		Mobile M1=new Mobile ();
		M1.setName("VIVO");
		System.out.println(M1.getName());
		M1.setPrice(23000);
		System.out.println(M1.getPrice());
	}

}
