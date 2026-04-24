package JavaPracticePrograms;

import java.util.HashMap;

public class DuplicateCharacterinString {

	public static void main(String[] args) {
		String Str ="automation";
		HashMap<Character,Integer> map=new HashMap<>();
		
		for(char c:Str.toCharArray())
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
		for(Character key:map.keySet())
		{
			if(map.get(key)>1)
			{
				
				System.out.println(key);
				
			}
		}

	}

}
