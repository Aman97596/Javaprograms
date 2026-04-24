package JavaPracticePrograms;

public class ReverseCompleteSentence {

	public static void main(String[] args) {
		String str= "My Name is Aman.";
		
		String reversedString="";
		
		for(int i=str.length()-1; i>=0;i--)
		{
			reversedString=reversedString +str.charAt(i);
		}

		System.out.println(reversedString);
	}

}
