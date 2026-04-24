package JavaPracticePrograms;

public class SeparatelettersandAlphabets {

	public static void main(String[] args) {
		String str ="a1b2c3";
		String letter= "";
		String Digit="";
		
		
		
		for(char c:str.toCharArray())
		{
			if(Character.isLetter(c)) {
				letter=letter +c;
			}
			else if(Character.isDigit(c)){
				
				Digit=Digit+c;
			}
			
			
		}
		System.out.println(letter +Digit);

	}

}
