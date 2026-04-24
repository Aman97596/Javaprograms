package collection;

import java.util.*;

public class Program19 {

	public static void main(String[] args) {
		ArrayList x=new ArrayList();
		x.add(324);
		x.add(345);
		x.add(45);
		x.add(345);
		System.out.println(x);
		
		Iterator p=x.iterator();
		System.out.println(p.hasNext());
		System.out.println(p.hasNext());
		System.out.println(p.hasNext());
		System.out.println(p.hasNext());
		System.out.println(p.hasNext());
		System.out.println("=============");
		System.out.println(p.next());
		System.out.println(p.next());
		System.out.println(p.next());
		System.out.println(p.next());
		System.out.println(p.next());

	}

}
