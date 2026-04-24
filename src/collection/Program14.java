package collection;

import java.util.ArrayList;
import java.util.List;

public class Program14 {

	public static void main(String[] args) {
		List<Integer> a= new ArrayList<Integer>();
		List<Integer> b= new ArrayList<Integer>();
		a.add(565);
		a.add(323);
		a.add(1441);
		a.add(6784);
		a.add(490);
		
		for(Integer x :a)
		{
			int p=x;
			int rev=0;
			int rem=0;
			while(x>0)
			{
			rem=x%10;
			rev=rev*10+rem;
			x=x/10;
		
			}
			if(rev==p)
			{
				
				 b.add(p);
				 System.out.println(b);
			}
			
			
		}

	}

}
