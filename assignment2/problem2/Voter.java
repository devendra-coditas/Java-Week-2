package assignment2.problem2;

public class Voter{
	int age;
	String name;
	public Voter(int age, String name) {
		super();
		if(age>=18)
		{
		this.age = age;
		}
		else {
			throw new InvalidAgeException();
		}
		this.name = name;
	}
	
}

