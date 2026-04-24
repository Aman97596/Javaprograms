package javaprogramming;



public class Program28 {
	public static void main(String[] args)
	{
		for(int i=1;i<=100;i++)
	
	{
		int n=i;
		int sum=0;
		int prod=1;
		int temp=n;
		while(n>0)
		{
			int r=n%10;
			sum=sum+r;
			prod=prod*r;
			n=n/10;
		}
	
		if(sum+prod==temp)
		{
			System.out.println(temp+ " special number");
		}
		}
		}
	}

	
	
