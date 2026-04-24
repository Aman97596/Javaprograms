package encapsulation;

import java.util.Scanner;

public class Student {
	static int pwd=12345678;
	private String name;
	private int age;
	
	public String getName()
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your password");
		int x=sc.nextInt();
		if(pwd==x) 
		{
			return name;
			
		}
		else
		{ 
			System.out.println("Your password is wrong");
			return null;
		}
	}
	public void setName(String name)
	{
		//validate
		this.name=name;
	}
	public int getAge()
	{
		//validate
		return age;
	}
	public void setAge(int age)
	{
		//validate
		this.age=age;
	}
}



