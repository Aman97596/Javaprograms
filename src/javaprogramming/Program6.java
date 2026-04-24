package javaprogramming;
import java.util.Scanner;

public class Program6 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int age=sc.nextInt();
		System.out.println("Enter the weight");
		int weight=sc.nextInt();
		sc.close();
		if(age>18)
		{
			
			if(weight>55)
			{ 
				System.out.println("He is eligible for donating blood");
				
			}
			else
			{
				System.out.println("Person weight is less");
			}}
			else
			{
				System.out.println("Person is under age");
			}
		}
		
}


