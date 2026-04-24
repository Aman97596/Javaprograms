package collection;

import java.util.ArrayList;
import java.util.List;

public class Program9 {

	public static void main(String[] args) {
		List a= new ArrayList();
		a.add(567);
		a.add(324);
		a.add(4568);
		a.add(6784);
		a.add(490);
		for(Object x:a){
			Integer j =(Integer)(x);
			int p=j;
			int count = 0;
			while(p>=1) {
				p=p/10;
				count++;
			}
			if(count==3) {
				System.out.println(x);
			}
				
			
			
				
			
		}

	}

}
