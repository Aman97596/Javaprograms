package collection;

import java.util.ArrayList;
import java.util.Collection;

public class Program3 {

	public static void main(String[] args) {
		Collection c= new ArrayList();
		Collection c1=new ArrayList();
		Collection c3=new ArrayList();
		c3.add(13.6);
		c3.add("Mohan");
		c3.add(12);
		c3.add(100);
		c3.add(240);
		c1.add(56);
		c1.add(60);
		c.add(12);
		c.add("Mohan");
		c.add(13.6);
		c.addAll(c);
		c1.addAll(c);
		System.out.println(c.contains(13.6));
		System.out.println(c.contains(103.6));
		System.out.println(c.containsAll(c1));
		System.out.println(c1.containsAll(c));
		System.out.println(c1.containsAll(c3));
		c1.addAll(c3);
		System.out.println(c1);
		c1.remove(12);
		System.out.println(c1);
		c1.removeAll(c);
		System.out.println(c1);
		c1.retainAll(c3);
		System.out.println(c1);
		c1.clear();
		System.out.println(c1);
	}

}
