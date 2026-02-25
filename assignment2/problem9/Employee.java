package assignment2.problem9;

public class Employee {
	int employeeId;
	String Ename;
	
public Employee(int employeeId,String Ename){
	this.employeeId=employeeId;
	this.Ename=Ename;
}

@Override
public String toString() {
	return "Employee [employeeId=" + employeeId + ", Ename=" + Ename + "]";
}
	
}
