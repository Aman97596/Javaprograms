
package method_Shadowing;

public class BrowserDriver {
	public static void main(String[] args) {
		Browser b=new Edge();
		System.out.println(b.i);
		System.out.println(Edge.j);
		
		Edge.open();
		b.search();
		
		Edge e=new Bing();
		Edge.open();
		System.out.println(e.i);
		System.out.println(Edge.j);
		e.search();
		Bing b1=new Bing();
		Bing.open();
		System.out.println(b1.i);
		System.out.println(Bing.j);
		b1.search();
	}


}
