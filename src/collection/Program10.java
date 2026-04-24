package collection;

import java.util.ArrayList;
import java.util.List;

public class Program10 {

	public static void main(String[] args) {
		List a= new ArrayList();
		a.add(5);
		a.add(324);
		a.add(456);
		a.add(678);
		a.add(490);
		a.add(97);
		for(Object x:a) {
		Integer p=(Integer)(x);
		int Q=p;
		int i=2;
		int count=0;
		while(i<=Q/2)
		{
			if(Q%i ==0) 
			count++;
			i++;
		}
		if(count==0)
		{
			System.out.println("prime number is :"+Q);
		}

	}
	}

}
