package javaprogramming;

import java.util.Scanner;

public class Program26 {
	static int findfact(int n)
	{int fact=1;
	while(n>0)
	{
		fact=fact*n;
		n--;
	}
	return fact;
	
}
public static void  main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int n=sc.nextInt();
	int temp=n,sum=0;
	{
		while(n>0)
		{
			int r=n%10;
		
	int s= findfact(r);
	sum=sum+s;
	n=n/10;
		}
	if(sum==temp)
	{
		System.out.println("Strong Number");
	
}
	else
	{
		System.out.println("Not a strong number");
	}
}
}
}

