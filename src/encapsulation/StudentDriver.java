package encapsulation;

public class StudentDriver {
	public static void main(String[] args)
	{
		Student S1=new Student ();
		S1.setName("Aman");
		System.out.println(S1.getName());
		S1.setAge(23);
		System.out.println(S1.getAge());
	}

}
