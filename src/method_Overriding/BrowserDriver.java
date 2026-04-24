package method_Overriding;

public class BrowserDriver {
	public static void main(String[] args) {
		firefox f=new firefox();
		f.open();
		Browser b=new firefox();
		b.open();
		
		Browser b1=new Edge();
		b1.open();
		
		Browser b2=new Chrome();
		b2.open();
		
	}


}
