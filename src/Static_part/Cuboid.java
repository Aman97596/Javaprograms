package Static_part;

public class Cuboid {
	int length;
	int breadth;
	int height;
	Cuboid(int l, int b , int h)
	{
		length= l;
		breadth=b;
		height=h;
	}
	public void findVolume()
	{	
		double Volume=length*breadth*height;
		System.out.println("Volume of Cuboid is :" + Volume);
		
	}
	public void findLateralsurfacearea()
	{
		double Lateralsurfacearea=2*(length+breadth)*height;
		System.out.println("Lateral Surface Area of Cuboid is: " + Lateralsurfacearea);
	}
	public void findTotalsurfacearea()
	{
		double Totalsurfacearea=length*breadth+breadth*height+length*height;
		System.out.println("Total surface area of cuboid is :" + Totalsurfacearea);
		
	}
}
