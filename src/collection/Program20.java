package collection;

import java.util.*;

public class Program20 {

	public static void main(String[] args) {
		ArrayList x=new ArrayList();
		x.add(324);
		x.add(345);
		x.add(45);
		x.add(345);
		System.out.println("iterator starts");
		Iterator itr=x.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("Iterator ends");

	}

}
