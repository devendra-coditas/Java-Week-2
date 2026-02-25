package assignment2.problem3;

public class FullTimeEmployee extends Employee{
	int days;
	public FullTimeEmployee(int days,String name) {
		super(name);
		this.days = days;
	}

 
	@Override
	double calculateSalary() {
		super.salary=days*650;
		return salary;
	}
	
}