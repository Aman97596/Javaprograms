package inheritance;

public class ABDriver {
	public static void main(String[] args) {
		A a=new A();
		System.out.println(a.i);
		a.test();
		System.out.println("===========");
		B b=new B();
		System.out.println(b.i);
		System.out.println(b.j);
		b.test();
		b.demo();
	}
}
