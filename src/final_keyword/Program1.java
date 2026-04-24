package final_keyword;

public class Program1 {
	public static void main(String[] args)
	{
	
	final int a=17;// cannot be assigned again
		 final int b;// can be assigned only once but in main methods
		 b=14;
		System.out.println(a);
		System.out.println(b);
}
}
