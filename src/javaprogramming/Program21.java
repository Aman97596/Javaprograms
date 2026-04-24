package javaprogramming;

import java.util.Scanner;

public class Program21 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int count=0;
		int temp=n,fact=1;
		while(n>0)
		{
			n=n/10;
			count=count+1;
		}

		System.out.println("Number of digits:" + count);
		if(count%2==0)
		{
			
			
			while(temp>0)
			
				{
				fact=fact*temp;
				temp--;
				}	
			
			System.out.println("Factorial is:" + fact);
			
			
		}
		else
		{
		System.out.println("Factorial will not be calculated");
		
		}
	
}

}