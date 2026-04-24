package javaprogramming;

public class Program49 {
public static void main(String[] args) {
	
		int k=65;
		for(int i=0;i<5;i++)
		{ 
			
			for(int j=0; j<5; j++)
			{
				if(i>=j )
				{
				System.out.print( (char) k++ +" ");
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
