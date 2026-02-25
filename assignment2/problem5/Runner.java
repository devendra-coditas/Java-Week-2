package assignment2.problem5;

public class Runner {
	
	public static void main(String[] args) {
		Student s=new Student(10, "devendra");
		int i= 20;
		System.out.println("Primitive Before Call"+ i);
		modifyPrimitive(i);
		System.out.println("Primitive After Call"+ i);
		System.out.println("----------------------------");
		System.out.println("Object Before Call"+ s);
		modifyObject(s);
		System.out.println("Object After Call"+ s);
		
		
	}
	static void modifyPrimitive(int i) {
		i=10;
		System.out.println(i);
	}
	static void modifyObject(Student s)
	{
		s.name="raj";
	}
}


