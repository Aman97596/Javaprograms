package JavaPracticePrograms;

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		String str="Hello My name is Aman";
		String[] words = str.split(" ");
		
		
		String result="";
		for(String word:words)
		{
			String rev=" ";
			for(int i=word.length()-1; i>=0; i--)
			{
				
				 rev =rev+ word.charAt(i); 
				
			}
			result=result +rev + " ";
		}

		System.out.println(result);
	}

}
