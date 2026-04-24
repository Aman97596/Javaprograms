package MethodOverloading;

public class Calculator {
	public static void main(String[] args)
	{
		sum(12,12.45);
		sum(12.5,12.78);
		sum(12,34);
		sum(12,34,45);
	}
public static void sum(int a,int b)
{
	System.out.println("The sum is:"+ (a+b));
}
public static void sum(int a,int b,int c)
{
	System.out.println("The sum is:"+ (a+b+c));
}
public static void sum(double a,double b)
{
	System.out.println("The sum is:"+ (a+b));
}
public static void sum(double a,int b)
{
	System.out.println("The sum is:"+ (a+b));
}
public static void sum(int a,double b)
{
	System.out.println("The sum is:"+ (a+b));
}
}
