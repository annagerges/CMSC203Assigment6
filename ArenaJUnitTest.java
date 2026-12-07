/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Managing the arena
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

 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }
    
    @Test
    void testConstructorAndInitialValues() {
    	//test that the constructor works
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test    
    void testSetSize() {
    	 arena.setSize(128, 234.5);
    	 
    	 //test if the setSize() function works
    	 assertEquals(128, arena.getLength(), 0.001, "Updated length is incorrect.");
    	 assertEquals(234.5, arena.getWidth(), 0.001, "Updated width is incorrect.");
    }

    @Test
    void testSetColor() {
    	arena.setColor("Green");
    	
    	//teste setColor() function
    	assertEquals("Green", arena.getColor(), "Updated color is incorrect.");
    }

    @Test
    void testSetBuildingType() {
    	arena.setBuildingType("Sky Scraper");
    	
    	//test setBuildingType() functions
    	assertEquals("Sky Scraper", arena.getBuildingType(), "Updated building type is incorrect.");
    }
      
    @Test
    void testToString() {
    	//test toString function
    	assertEquals("Building Type: Arena\nColor: Blue\nLength: 100.00\nWidth: 50.00", arena.toString(), "toString function is incorrect");
    }
    
    
}
