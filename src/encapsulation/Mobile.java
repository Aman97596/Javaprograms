package encapsulation;

import java.util.Scanner;

public class Mobile {
	static int pwd=1234567;
	private String name;
	private int price;
	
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
	public int getPrice()
	{
		//validate
		return price;
	}
	public void setPrice(int price)
	{
		//validate
		this.price=price;
	}
}




