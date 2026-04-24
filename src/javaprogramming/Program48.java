package javaprogramming;

public class Program48 {
public static void main(String[] args) {
		
		for(int i=0;i<5;i++)
		{ 
			int k=1;
			for(int j=0; j<5; j++)
			{
				if(i>=j )
				{
				System.out.print(k++%2 +" ");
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
