/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Testing the ticketing office building class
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

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
    	office=new TicketingOffice("Blue", 100.0, 50.0);
    }

    @Test
	//testConstructor()
        //Student Code
    void testConstructor() {
    	assertEquals("Blue", office.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, office.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, office.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", office.getBuildingType(), "Initial building type is incorrect.");
    }
	
    @Test
	//testSetSize()
        //Student Code
    void testSetSize() {
    	office.setSize(128, 234.5);
   	 	assertEquals(128, office.getLength(), 0.001, "Updated length is incorrect.");
   	 	assertEquals(234.5, office.getWidth(), 0.001, "Updated width is incorrect.");
    }
	
	@Test
	//testSetColor()
        //Student Code
	void testSetColor() {
		office.setColor("Green");
    	assertEquals("Green", office.getColor(), "Updated color is incorrect.");
	}

    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	office.setBuildingType("Sky Scraper");
    	assertEquals("Sky Scraper", office.getBuildingType(), "Updated building type is incorrect.");
    }
     
    @Test
	//testToString()	
        //Student Code
    void testToString() {
    	assertEquals("Building Type: Ticketing Office\nColor: Blue\nLength: 100.00\nWidth: 50.00", office.toString(), "toString function is incorrect");
    }
	
}
