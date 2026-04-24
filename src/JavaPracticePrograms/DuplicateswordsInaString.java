package JavaPracticePrograms;

import java.util.HashMap;
import java.util.Map.Entry;

public class DuplicateswordsInaString {

	public static void main(String[] args) {
		 String str = "Java Selenium Java Automation Selenium Testing";

	        String[] words = str.split(" ");

	        HashMap<String, Integer> map = new HashMap<>();

	        for(String word : words) {

	            if(map.containsKey(word)) {
	                map.put(word, map.get(word) + 1);
	            } else {
	                map.put(word, 1);
	            }
	        }

	        System.out.println("Duplicate words:");

	        for(Entry<String, Integer> entry : map.entrySet()) {

	            if(entry.getValue() > 1) {
	                System.out.println(entry.getKey() + " : " + entry.getValue());
	            }
	        }
		
		
	}


}
