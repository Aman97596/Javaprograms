package collection;

import java.util.ArrayList;
import java.util.List;

public class Program12 {

	public static void main(String[] args) {
		List a=new ArrayList();
		System.out.println(a.size());
		a.add(345);
		a.add(367);
		System.out.println(a.size());
		a.add(2, 478);
		System.out.println(a);
		a.add(3, 908);
		System.out.println(a);
		

	}

}
