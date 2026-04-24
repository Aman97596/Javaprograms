package bsicoops;

public class Tv {
	String Name;
	double Size;
	int Price;
	Tv(String N, double S, int p)
	{
		Name=N;
		Size=S;
		Price=p;
	}
	public void displayTv()
	{
		System.out.println("Name is :" +Name);
		System.out.println("Size is :" +Size);
		System.out.println("Price is :" +Price);
	}

}
