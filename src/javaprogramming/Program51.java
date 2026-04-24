package javaprogramming;

public class Program51 {
	public static void main(String[] args) {
		
		char k='A';
		for(int i=0;i<5;i++)
		{ 
			
			for(int j=0; j<5; j++)
			{
				if(!(i+j<=1||i+j>=7||i-j>=3||j-i>=3) )
				{
				System.out.print(k++ +" ");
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
