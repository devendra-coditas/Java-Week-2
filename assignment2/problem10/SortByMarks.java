package assignment2.problem10;

import java.util.Comparator;

public class SortByMarks implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return o1.name.compareToIgnoreCase(o2.name);
	}
}
