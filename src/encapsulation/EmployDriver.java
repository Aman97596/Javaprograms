package encapsulation;

public class EmployDriver {
	public static void main(String[] args)
	{
		Employ E1=new Employ();
		E1.setName("Mohan");
		System.out.println(E1.getName());
		E1.setAge(23);
		System.out.println(E1.getAge());
	}

}
