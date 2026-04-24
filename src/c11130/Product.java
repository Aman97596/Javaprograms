 package c11130;

public class Product {
	String productName;
	double productPrice;
	
	public Product(String productName, double productPrice)
	{
		this.productName = productName;
		this.productPrice = productPrice;
	}

	public String toString()
	{
		return "Product Name : "+productName + " and Product Price: "+productPrice;
	}
}
