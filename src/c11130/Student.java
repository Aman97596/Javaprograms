package c11130;

public class Student {
	String name;
	int age;

    public Student(String name,int age)
     {
    	 this.name=name;
    	 this.age=age;
     }
     public String toString()
     {
    	 return "Name: " +  name + "Age: "  + age;
     }
}