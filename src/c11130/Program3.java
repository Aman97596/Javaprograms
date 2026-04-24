package c11130;

public class Program3 {
	public static void main(String[] args)
	{
		//FileWriter f=new FileWriter("xyz.txt");
		//used to search a class file
		System.out.println("Starting");
		try {
			System.out.println(Class.forName("java.util.Scanner"));
		}catch(Exception e)
		{
			System.out.println("We are handling the Exception");
			
		}
          System.out.println("Ending of program");
}
}