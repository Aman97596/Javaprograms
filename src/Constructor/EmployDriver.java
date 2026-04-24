package Constructor;

public class EmployDriver {
	public static void main(String[] args) 
	{
		Employ f1=new Employ("Aman", 13000, 32);
		f1.displayEmploy();
		Employ f2=new Employ("Amit");
		f2.displayEmploy();
		Employ f3=new Employ("Neha", 32);
		f3.displayEmploy();
		Employ f4=new Employ("Rohan", 25000);
		f4.displayEmploy();
		Employ f5=new Employ();
		f5.displayEmploy();
	

}
}