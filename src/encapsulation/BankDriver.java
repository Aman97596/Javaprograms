package encapsulation;

public class BankDriver {
	public static void main(String[] args)
	{
		Bank B1=new Bank ();
		B1.setName("SBI");
		System.out.println(B1.getName());
		B1.setaddress("Moradabad");
		System.out.println(B1.getaddress());
	}

}
