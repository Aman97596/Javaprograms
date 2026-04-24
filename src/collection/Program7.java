package collection;

import java.util.ArrayList;
import java.util.List;

public class Program7 {

	public static void main(String[] args) {
		List a= new ArrayList();
		a.add(567);
		a.add(324);
		a.add(456);
		a.add(678);
		a.add(490);
		for(Object x:a) {
			Integer p=(Integer)x;
			if(p%2==0)
			{
				System.out.println(p);
			}
		}

	}

}
