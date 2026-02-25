package assignment2.problem2;

public class Runner {
	public static void main(String[] args) {
		try {
			Voter v=new Voter(17,"dc");
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
	}

}


