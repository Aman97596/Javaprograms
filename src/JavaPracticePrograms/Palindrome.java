package JavaPracticePrograms;

public class Palindrome {

	public static void main(String[] args) {
		String str="hello";
		String Reverse="";
		
		for(int i=str.length()-1; i>=0;i--)
		{
			Reverse=Reverse+str.charAt(i);
		}

		if(str.equalsIgnoreCase(Reverse))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}

}
