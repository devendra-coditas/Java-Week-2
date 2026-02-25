package assignment2.problem2;

public class InvalidAgeException extends RuntimeException{
	InvalidAgeException(){
		super("Please Register When Age is 18!");
	}
}
