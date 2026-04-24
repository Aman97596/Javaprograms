package collection;

import java.util.ArrayList;
import java.util.List;

public class Program15 {

	public static void main(String[] args) {
		List<Integer> a= new ArrayList<Integer>();
		a.add(20);
		a.add(16);
		a.add(625);
		a.add(98);
		a.add(81);
		for(Integer x:a)
		{
			int count =0;
			int i=1;
			while(i<=x)
			{
				if(x%i==0)
				{
					count++;
				}
				i++;
			}
			if(count==5)
			{
				System.out.println("the five factors of number is "+ x);
			}
		}

	}

}
