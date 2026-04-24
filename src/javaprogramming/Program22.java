package javaprogramming;

import java.util.Scanner;

public class Program22 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int rem,sum=0,temp=n;
		while(n>0)
		{
			rem=n%10;
			int fact=1;
			while(rem>0)
			{
				fact=fact*rem;
				rem--;
			}
			sum=sum+fact;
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
