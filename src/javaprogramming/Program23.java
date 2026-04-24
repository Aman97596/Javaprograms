package javaprogramming;

import java.util.Scanner;

public class Program23 {
	static int sum(int a ,int b)
	 {
	
		return a+b;
	 }
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		System.out.println("Enter the number");
		int b=sc.nextInt();
		  
		 
		  int x=sum(a,b);
		  
if(x%2==0)
{
	System.out.println("Even number");
	
}
else
{
	System.out.println("Odd Number");
	
}
	}

}	

