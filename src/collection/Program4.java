package collection;

import java.util.*;

public class Program4 {
	public static void main(String[] args) {
		List a= new ArrayList();
		a.add("Mohan");
		a.add(324);
		a.add(456);
		a.add(678);
		a.add(490);
		System.out.println(a.get(2));
		System.out.println(a);
		System.out.println("Iterate using for loop");
		for(int i=0; i<a.size(); i++)
		{
			System.out.println(a.get(i));
		}
		System.out.println("====Iterate by using for each loop====");
		for(Object x:a)
		{System.out.println(x);
		
	}
	
	}
}
