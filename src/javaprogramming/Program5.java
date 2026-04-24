package javaprogramming;
import java.util.Scanner;

public class Program5 {
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int year=sc.nextInt();
	if(((year%4==0)&&(year%100!=0))||(year%400==0))
		System.out.println("Leap Year");
	else
	
		System.out.println("Common year");
		
	
	}
	
	

}
