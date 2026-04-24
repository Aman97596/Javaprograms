package c11130;

import java.util.ArrayList;

public class SumPrimeNumbersInList {
	public int sumAllPrimeNumbers(ArrayList<Integer> al)
	{
		int sum=0;
		for(Integer i : al)
		{
			sum = sum+i;
		}
		return sum;
	}
}
