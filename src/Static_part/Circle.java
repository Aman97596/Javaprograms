package Static_part;

public class Circle {
	int radius;
	Circle(int r)
	{
		radius=r;
	}
public void findArea()
{
	double area=3.14*radius*radius;
	System.out.println("Area of Circle is :" + area);
	
	
}
public void findCircumference()
{
	double circumference=2*3.14*radius;
	System.out.println("The Circumference of circle is :" + circumference);
}
}
