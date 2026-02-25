package assignment2.problem3;

public class PartTimeEmployee extends Employee{
	int hours; 
	public PartTimeEmployee(int hours,String name) {
		super(name);
		this.hours = hours;
	}
	@Override
	double calculateSalary() {
		super.salary=hours*50;
		return salary;
	}
	
}
