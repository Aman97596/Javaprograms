package javaprogramming;
import java.util.Scanner;
public class Program17 {
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the base");
	int n=sc.nextInt();
	System.out.println("Enter the power");
	int p=sc.nextInt();
	sc.close();
	int result=1;
	while(p>0)
	{
		result=result*n;
		p--;
		
	}
	System.out.println("Result is :" + result);

	}	


}
