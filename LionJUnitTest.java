/*
 * Class: CMSC 203


 * Instructor: Husien Aygun
 * Description: Testing Lion class
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
/*
 * 
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LionJUnitTest {

    private Lion lion;

    @BeforeEach
    void setUp() {
        lion = new Lion("Simba", 6, "Panthera leo", "Golden");
    }

    @Test
    void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    @Test
    void testEqualsWithSameAttributes() {
        Lion sameLion = new Lion("Simba", 6, "Panthera leo", "Golden");
        assertEquals(lion, sameLion);
    }

}
