package JavaPracticePrograms;

import java.util.HashMap;

public class FirstNonRepeating {

	public static void main(String[] args) {
        String str="automation";
		
		HashMap<Character,Integer> map=new HashMap<>();
		
		for(char c:str.toCharArray())
		{
			if(map.containsKey(c))
			{
				map.put(c, map.get(c) +1);
			}
			else
			{
				map.put(c, 1);
			}
		}

		for(char c:str.toCharArray())
		if(map.get(c)==1)
		{
			System.out.println("First Non-Repeating Character is  " + c);
			break;
		}

	}

}
