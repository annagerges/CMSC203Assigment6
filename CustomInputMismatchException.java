/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Custom message for input mismatch errors
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
import java.util.InputMismatchException;

// Custom exception class for input mismatches
// Student Code
public class CustomInputMismatchException extends InputMismatchException{
	public CustomInputMismatchException(String message) {
		super(message);
	}
	
	public CustomInputMismatchException() {
	    super("Invalid input. Please enter a valid number.");
	}
	
	
}
