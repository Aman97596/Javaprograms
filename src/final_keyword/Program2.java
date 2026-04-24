package final_keyword;

public class Program2{
String name="Aman";
static int ramsize=6;
public static void start()
{
	System.out.println("Starts methods");
}
public  void play()
{
	System.out.println("Play method starts");
	
}
	public static void main(String[] args) {
	System.out.println(ramsize);
	start();
	Program2 p=new Program2();
	
	System.out.println();	
	}

}
