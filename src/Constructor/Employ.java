package Constructor;

public class Employ {
	String name;
	int salary;
	int age;
	Employ()
	{
		System.out.println("Employ is created");
		
	}
	Employ(String name)
	{
		this();
		this.name=name;
	}
	Employ(String name,int salary)
	{
		this(name);
		this.salary=salary;
	}
	
	Employ(String name,int salary,int age)
	{
		this(name,salary);
		this.age=age;
		
	}
	public  void displayEmploy()
	{
		System.out.println("Name is:" + this.name);
		System.out.println("salary is:" + this.salary);
		System.out.println("age is :" + this.age);
}
}


