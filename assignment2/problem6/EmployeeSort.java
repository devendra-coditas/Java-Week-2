package assignment2.problem6;

import java.util.ArrayList;
import java.util.List;

public class EmployeeSort {
	public static void main(String[] args) {
		List<String> name=new ArrayList<String>();
		name.add("devendra");
		name.add("Raj");
		name.add("Aditya");
		name.add("Atharv");
		name.add("Lalit");
		name.add("Bhargav");
		name.add("Khilesh");
		name.add("Rohit");
		name.add("Akansha");
		name.forEach(x->System.out.print(x+" "));
		System.out.println();
		name.stream().filter(n->n.startsWith("A")).forEach(x->System.out.println(x));
		name.sort(null);
		System.out.println(name);
	}

	

}
