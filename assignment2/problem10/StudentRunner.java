package assignment2.problem10;

import java.util.ArrayList;
import java.util.Collections;

public class StudentRunner {
	public static void main(String[] args) {
		Student s1= new Student(1,"Devendra",100);
		Student s2= new Student(2,"Raj",79);
		Student s3= new Student(3,"Bhargav",12);
		Student s4= new Student(8,"Rohit",90);
		Student s5= new Student(7,"Khilesh",100);
		ArrayList<Student> s=new ArrayList<Student>();
		s.add(s1);
		s.add(s2);
		s.add(s3);
		s.add(s4);
		s.add(s5);
		System.out.println(s);
		Collections.sort(s);
		System.out.println(s);
		Collections.sort(s,new SortByMarks());
		System.out.println(s);
	
	}

}
