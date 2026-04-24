package c11130;
import java.util.*;
public class StudentArrayList {

	public static void main(String[] args) {
		ArrayList <Student> al=new ArrayList<Student>();
		al.add(new Student("java",25));
		al.add(new Student("python",15));
		al.add(new Student("Ram",20));
		al.add(new Student("jack",22));
		al.add(new Student("rahul",23));
		{
		System.out.println(al);
	}
	}
}
