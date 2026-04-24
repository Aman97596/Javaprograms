package JavaPracticePrograms;

public class LongestWordInTheSentence {

	public static void main(String[] args) {
		 String Str="Java Selenium Testing";
		 
		 String[] Words = Str.split(" ");
		 
		 String longest=" ";
		 
		 for(String word:Words)
		 {
			 if(longest.length()<word.length())
			 {
				 longest=word;
			 }
		 }
		 
		 System.out.println(longest);

	}

}
