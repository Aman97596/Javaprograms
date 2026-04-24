package JavaPracticePrograms;

public class VowelsandConsonents {

	public static void main(String[] args) {
		String str = "Aman Munjal";
		int vowels=0;
		int consonents=0;
		
		str=str.toLowerCase();
		
		for(int i=0; i<=str.length()-1;i++)
		{
			char c = str.charAt(i);
			
			if(c>='a' && c <='z' )
			{
				if(c=='a'|| c=='e' || c=='i'|| c=='o' || c=='u')
						{
					
					vowels++;
						}
				else
					consonents++;
			}
		}

		System.out.println("Vowels = "+ vowels);
		System.out.println("Consonents = "+ consonents);
	}

}
