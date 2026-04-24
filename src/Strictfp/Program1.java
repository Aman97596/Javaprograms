package Strictfp;

public  strictfp class Program1 {
	public static void main(String[] args) {
		sum();
	}
	public  static void sum() 
	{
		double a=3.4565e+34;
		double b=4.4566e-12;
		double c=465.567e+38;
		double result=a*b+c;
		System.out.println(result);
		
	}

}
