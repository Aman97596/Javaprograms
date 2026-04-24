package c11130;

import java.util.*;

public class PrimeNumberMethod {

	public static void main(String[] args) {
		System.out.println(PrimeArrayList(100,200));
	
	}
	

	
	public static ArrayList<Integer>PrimeArrayList(int m, int n) 
	{
		ArrayList<Integer> al=new ArrayList<Integer>();
		for(int i=m; i<=n;i++)
		{
			int num=i;
			boolean result=true;
			for(int j=2; j<num ; j++)
			{
				if(num%j==0)
				{
					result=false;
				break;
			}
		}
		
		if(result)
		{
			al.add(num);
		}
	
	
	
		}
		return al;
	}

}