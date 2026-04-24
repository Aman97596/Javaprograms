package collection;


import java.util.*;

public class Program2 {

	public static void main(String[] args) {
		Collection c= new ArrayList();
		Collection c1=new ArrayList();
		c1.add(56);
		c1.add(60);
		System.out.println(c);
		c.add(12);
		c.add("mohan");
		c.add(13.6);
		System.out.println(c);
		c.addAll(c);
		System.out.println(c);
		c.add(c);
		System.out.println(c);
		
		System.out.println(c1);
		c1.addAll(c);
		System.out.println(c1);
		
		
	}

}
