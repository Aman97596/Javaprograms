package encapsulation;

import java.util.Scanner;

public class Bank {
	static int pwd=123456;
	private String name;
	private String address;
	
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
	public String getaddress()
	{
		//validate
		return address;
	}
	public void setaddress(String address)
	{
		//validate
		this.address=address;
	}
}



