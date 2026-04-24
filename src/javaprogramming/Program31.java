package javaprogramming;

public class Program31 {
	public static void main(String[] args)
{
		int i=3;
		int a=0;
		int b=1;
		System.out.println(a);
		System.out.println(b);
		while(i<15)
		{
			int c=a+b;
			System.out.println(c);
			a=b;
			b=c;
			i++;
		}
		
}

}
