package Static_part;

public class Rectangle {
	int length;
	int breath;
	Rectangle(int l, int  b)
	{
		length=l;
		breath=b;
		
	}
public void findArea()
{
	double area=length*breath;
	System.out.println("Area of Rectangle is:" + area);
}
public void findPerimeter()
{
	double perimeter=2*(length+ breath);
	System.out.println("Perimeter of Rectangle is:" + perimeter);
}
}