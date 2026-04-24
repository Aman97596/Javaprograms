package Constructor;

public class AirConditionerDriver {
	public static void main(String[] args) 
	{
		AirConditioner f1=new AirConditioner();
		f1.displayAirConditioner();
		AirConditioner f2=new AirConditioner("Voltas", 400);
		f2.displayAirConditioner();
		AirConditioner f3=new AirConditioner("Samsung",3001,200);
		f3.displayAirConditioner();
		AirConditioner f4=new AirConditioner("Hier");
		f4.displayAirConditioner();
		AirConditioner f5=new AirConditioner();
		f5.displayAirConditioner();
	
	

}

}
