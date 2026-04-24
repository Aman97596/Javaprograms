package javaprogramming;

public class Program30 {
		public static void main(String[] args)
		{
			for(int j=1;j<=50;j++)
			{
		int n=j;
		int count=0;
		int i=1;
		while(i<=n)
		{
			if(n%i==0)
			{
				count++;
			}
				i++;
			
		}
		if(count==2)
		{
			System.out.println("Prime number " +   n);
			
					
		}
		
		
		}
		

	}


}
