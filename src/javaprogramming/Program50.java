package javaprogramming;

public class Program50 {
	public static void main(String[] args) {
		
		
		for(int i=0;i<5;i++)
		{ 
			
			for(int j=0; j<5; j++)
			{
				if((i+j<=1||i+j>=7||i-j>=3||j-i>=3) )
				{
				System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
				System.out.println();

}
}
	

}
