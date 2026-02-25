package assignment2.problem10;

public class Student implements Comparable<Student> {
	int sid;
	String name;
	int marks;
	
	public Student(int sid, String name, int marks) {
		super();
		this.sid = sid;
		this.name = name;
		this.marks = marks;
	}
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Student o1) {
		
		return this.marks-o1.marks;
	}
}
