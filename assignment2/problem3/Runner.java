package assignment2.problem3;

public class Runner {
	public static void main(String[] args) {
		FullTimeEmployee f=new FullTimeEmployee(15, "devendra");
		f.calculateSalary();
		f.displayDetails();
		PartTimeEmployee p=new PartTimeEmployee(14, "raj");
		p.calculateSalary();
		p.displayDetails();
	} 
	

}




