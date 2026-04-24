package JavaPracticePrograms;

public class NumberFromAlphaNumericString {

	public static void main(String[] args) {
		String str ="Aman25626";
		String Number="";
		
		Number=str.replaceAll("[^0-9]", "");
		System.out.println(Number);
		
		

	}

}
