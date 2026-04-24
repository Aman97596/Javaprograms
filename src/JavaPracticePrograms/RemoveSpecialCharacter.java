package JavaPracticePrograms;

public class RemoveSpecialCharacter {

	public static void main(String[] args) {
		
		String str="Java()%#$%^^Selenium Au&*&*tom ation";
		
		String Result=str.replaceAll("[^a-zA-Z0-9]", "");
		
		System.out.println(Result);
		
	}

}
