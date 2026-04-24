package javaprogramming;

import java.util.Scanner;

public class Program29 {
	public static void main(String[] args)
	{Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int n=sc.nextInt();
	int i=1;
	int count=0;
	while(i<=n)
	{
		if(n%i==0)
		{
			count++;
		}
			i++;
		
	}
	if(count==2)
	{
		System.out.println("Prime number");
		
				
	}
	else
		{
		System.out.println("Not a prime Number");
		}
	
	}
	

}
