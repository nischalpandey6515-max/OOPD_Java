package workshop;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class Q9 {
public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	try {
		System.out.print("Enter your age:");
		int age = input.nextInt();
		
		if(age<18) {
			throw new IllegalArgumentException("Age must be 18 or above");
			
		}
		System.out.println("valid age");
	}
	catch (InputMismatchException e) {
		System.out.println("Exception: Please enter a valid integer.");
	}
	catch (NoSuchElementException e) {
		System.out.println("Exception: No age was provided.");
	}
	catch(IllegalArgumentException e) {
		System.out.println("Exception:"+e.getMessage());
	}
	input.close();
}
}
