/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Testing the main file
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

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
    	 Bird bird = new Bird("Shila", 3, "Robin", "Brown");
         circus.addAnimal(bird);
         List<Animal> animals = circus.getAnimals();
         assertEquals(1, animals.size());
         assertTrue(animals.get(0) instanceof Bird);
         assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
	   	 Bird bird = new Bird("Shila", 3, "Robin", "Brown");
	     circus.addAnimal(bird);
	     
	     circus.displayAllAnimals();
	     
	     String expected="Name: Shila\nAge: 3\nSpecies: Robin\nColor: Brown";
	     List<Animal> animal=circus.getAnimals();
	     
	     assertEquals(expected, animal.get(0).toString());
    }
    
    //Student Code
    @Test
    void testSortAnimalsByAge() {
	   	 Bird bird = new Bird("Shila", 3, "Robin", "Brown");
	   	 Dog dog=new Dog("Biggy", 5, "Mastiff", "Rainbow");
	   	 circus.addAnimal(dog);
	   	 circus.addAnimal(bird);
	   	 
	     List<Animal> expected = new ArrayList<>();
	     expected.add(bird);
	     expected.add(dog);
	     
	     
	     assertEquals(expected, circus.sortAnimalsByAge());
    }
    //Student Code

    @Test
    void testSortAnimalsByName() {
	   	 Bird bird = new Bird("Shila", 3, "Robin", "Brown");
	   	 Dog dog=new Dog("Zila", 5, "Mastiff", "Rainbow");
	   	 circus.addAnimal(dog);
	   	 circus.addAnimal(bird);
	   	 
	     List<Animal> expected = new ArrayList<>();
	     expected.add(bird);
	     expected.add(dog);
	     
	     assertEquals(expected, circus.sortAnimalsByName());
    }
    
    
    @Test
    void testSearchAnimalByName() {
	   	 Bird bird = new Bird("Shila", 3, "Robin", "Brown");
	   	 Dog dog=new Dog("Zila", 5, "Mastiff", "Rainbow");
	   	 circus.addAnimal(dog);
	   	 circus.addAnimal(bird);
	   	 
	   	 assertEquals(bird, circus.searchAnimalByName("Shila"));
    }

}



