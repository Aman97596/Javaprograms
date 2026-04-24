package c11130;
import java.util.*;
public class ProducctArrayList {
	public static void main(String[] args)
	{
		ArrayList<Product> al = new ArrayList<>();
		al.add(new Product("Car",450000));
		al.add(new Product("Book", 3500));
		al.add(new Product("Laptop", 67000));
		
		//System.out.println(al);
		
		for(Product prod:al)
		{
			System.out.println(prod);
		}
	}

}
