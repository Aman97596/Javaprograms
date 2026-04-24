package collection;

import java.util.ArrayList;
import java.util.List;

public class Program5 {
	public static void main(String[] args) {
		List a= new ArrayList();
		a.add("Mohan");
		a.add(324);
		a.add(456);
		a.add(678);
		a.add(490);
		System.out.println(a.get(3));
		System.out.println("============");
		Integer p=(Integer)a.get(3);
		System.out.println("============");
		System.out.println(p+50);
		
		
		for(Object x:a) {
			System.out.println(x);
		}

}
}