package assignment2.problem9;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class MapExample {
	public static void main(String[] args) {
		Employee e1= new Employee(1235,"Devendra");
		Employee e2= new Employee(12,"Raj");
		Employee e3= new Employee(35,"Bhargav");
		Employee e4= new Employee(801,"Rohit");
		Employee e5= new Employee(7507,"Khilesh");
		
		HashMap<Integer, String> hm= new HashMap<Integer, String>();
		hm.put(e1.employeeId,e1.Ename);
		hm.put(e2.employeeId,e2.Ename);
		hm.put(e3.employeeId,e3.Ename);
		hm.put(e4.employeeId,e4.Ename);
		hm.put(e5.employeeId,e5.Ename);
		System.out.println(hm);
		
		TreeMap<Integer, String> tm= new TreeMap<Integer, String>();
		tm.put(e1.employeeId,e1.Ename);
		tm.put(e2.employeeId,e2.Ename);
		tm.put(e3.employeeId,e3.Ename);
		tm.put(e4.employeeId,e4.Ename);
		tm.put(e5.employeeId,e5.Ename);
		System.out.println(tm);

		LinkedHashMap<Integer, String> lhm= new LinkedHashMap<Integer, String>();
		lhm.put(e1.employeeId,e1.Ename);
		lhm.put(e2.employeeId,e2.Ename);
		lhm.put(e3.employeeId,e3.Ename);
		lhm.put(e4.employeeId,e4.Ename);
		lhm.put(e5.employeeId,e5.Ename);
		System.out.println(lhm);
		
	}
}
