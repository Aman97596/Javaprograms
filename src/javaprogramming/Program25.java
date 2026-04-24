package javaprogramming;

import java.util.Scanner;

public class Program25 {
	static int findfact(int n)
	{
		int fact=1;
		while(n>0)
		{
			fact=fact*n;
			n--;
		}
		return fact;
	}

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		while(n>0)
		{
			int rem=n%10;
		
		int f=findfact(rem);
		
		System.out.println(f);
		n=n/10;
		
		}

	}

}
