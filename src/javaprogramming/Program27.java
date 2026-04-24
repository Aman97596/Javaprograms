package javaprogramming;

import java.util.Scanner;

public class Program27 {
	static int findCount(int n)
	{
		int count=0;
		while(n>0)
		{
			count++;
			n=n/10;
			
		}
		return count;
	}
	
	static int findPower(int base,int exp)
	{
		int pow=1;
		while(exp>0)
		{
			pow=pow*base;
			exp--;
		}
		return pow;
		}
	
	
	public static void  main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int n=sc.nextInt();
	int sum=0, temp=n;
	int c=findCount(n);
	while(n>0)
	{
		int r=n%10;
	
	int f=findPower(r,c);
	sum=sum+f;
	n=n/10;
	}
	if(sum==temp)
	{
		System.out.println("Armstrong Number");
	}
	else
	{
		System.out.println("Not an Armstrong Number");
}	
}
}
	