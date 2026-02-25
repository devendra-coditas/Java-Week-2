package assignment2.problem3;

public abstract class Employee{
	String name;
	double salary;
	abstract double calculateSalary();
	public Employee(String name) {
		this.name=name;
	}
	void displayDetails()
	{
		System.out.println("Name: "+name+", "+"Salary: "+salary);
	}
}
