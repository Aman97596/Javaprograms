package Constructor;

public class MobileDriver {
	public static void main(String[] args) 
	{
		Mobile f1=new Mobile("Samsung", 130, "Black");
		f1.displayMobile();
		Mobile f2=new Mobile("Apple", 140, "White");
		f2.displayMobile();
		
		Mobile f3=new Mobile();
		f3.displayMobile();
		
		Mobile f4=new Mobile("Nokia");
		f4.displayMobile();
		
		Mobile f5=new Mobile("Oppo", 80);
		f5.displayMobile();
	}

}

