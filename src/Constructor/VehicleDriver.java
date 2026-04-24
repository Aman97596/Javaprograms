package Constructor;



public class VehicleDriver {
	public static void main(String[] args)
	{	Vehicle V1=new Vehicle("Maruti",100,60,"black");
		V1.displayVehicle();
		Vehicle V2=new Vehicle("Maruti",100);
		V2.displayVehicle();
		Vehicle V3=new Vehicle();
		V3.displayVehicle();
		Vehicle V4=new Vehicle("Maruti");
		V4.displayVehicle();
		
	}

}
