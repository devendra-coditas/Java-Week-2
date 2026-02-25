package assignment2.problem1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception {
	public static void main(String[] args) {
		
		try(Scanner sc =new Scanner(System.in);) {
			
			System.out.print("Enter the First Value : ");
			int num1=sc.nextInt();
			
			System.out.print("Enter the Second Value : ");
			int num2=sc.nextInt();
			
			System.out.println("Result is : "+division(num1,num2));
			
		} 
		catch (ArithmeticException e) {
			
			System.out.println("Don't Divide by Zero!");
		}
		catch(InputMismatchException e){
			
			System.out.println("Please enter valid Value!");
		}
		finally {
			
			
			System.out.println("Program execution Completed");
		}
		
		
	}
	static int division(int a, int b)
	{	
		return a/b;
	}

}
