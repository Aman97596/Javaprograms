package JavaPracticePrograms;

public class CountWordsInSentence {

	public static void main(String[] args) {
		String str="My name is Aman.";
		int count=1;
		
		for(int i=0; i<=str.length()-1; i++)
		{
			if(str.charAt(i)==' ')
			{
				count++;
			}
		}
		System.out.println(count);

	}

}
