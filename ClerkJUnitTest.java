/*
 * Class: CMSC 203
 * Instructor: Husien Aygun
 * Description: Cerk Test
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClerkJUnitTest {

    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Acrobatic
        Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");

        // Test inherited fields and getters
        // Student Code
        assertEquals("John Brown", clerk.getName());
        assertEquals(35, clerk.getAge());
        assertEquals(10, clerk.getYearsWorked());
        assertEquals("Office Manager", clerk.getJob());
    }

    @Test
    public void testToString() {
        Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");
        // Student Code
        assertEquals("Name: John Brown\nAge: 35\nYears Worked: 10\nJob: Office Manager", clerk.toString(), "toString() is incorrect");
    }

}
