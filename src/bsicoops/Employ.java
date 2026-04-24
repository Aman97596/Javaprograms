package bsicoops;

public class Employ {
	String name;
	int age;
	String PhoneNumber;
	Employ(String n,int a,String p)
	{
		name=n;
		age=a;
		PhoneNumber=p;
		
	
}
public void displayEmploy()
{ System.out.println("Name is :" +name);
  System.out.println("Age is :" +age);
  System.out.println("PhoneNumber is :" +PhoneNumber);
}
}