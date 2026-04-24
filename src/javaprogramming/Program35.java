package javaprogramming;

public class Program35 {
	public static void main(String[] args)
	{for(int i=0;i<5;i++)
	{
		for(int j=0; j<5; j++)
		{
			if(j==2||(j>=2&&i+j==4)||(j>=2&&i==j) )
			
			System.out.print("*");
			else
				System.out.print("  ");
		}
			System.out.println();

}
}
}