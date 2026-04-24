package JavaPracticePrograms;

public class ReverseStringName {

	public static void main(String[] args) {
		
		String str="Aman Munjal";
		String ReversedString="";
		
		for(int i=str.length()-1; i>=0;i--)
		{
			ReversedString=ReversedString + str.charAt(i);
		}

		
		System.out.println("ReversedString  " +  ReversedString );
	}

}
