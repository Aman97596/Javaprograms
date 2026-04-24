package javaprogramming;
import java.util.Scanner;
public class Program8 {
	public static void main(String[] args)
	{
		int balance=10000;
		int upipin=1010;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount");
		int amount=sc.nextInt();
		if(amount>0)
		{
			System.out.println("Enter the userpin");
			int userpin=sc.nextInt();
			if(userpin==upipin)
			{
				if(amount<=balance)
				{
					System.out.println("Amount Transferred Successfully " + amount);
					
				}
				else
				{
					System.out.println("Insufficient Balance");
			}
		
		}
			else 
			{
				System.out.println("Invalid upipin");
				
				
			}
				
		}
	
		else
			{
			System.out.println("Entered amount must be greater than 1 rupee");
			
			}
			}

}
