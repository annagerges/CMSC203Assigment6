/*
 * Class: CMSC 203
 * Instructor: Husien Aygun
 * Description: Class to manage horses
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */

import java.util.Objects;
public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    //move and make sound
    @Override
    public void move() {
    	System.out.println(name+" is galloping.");
    }
	
    @Override
    public void makeSound() {
    	System.out.println(species+"s neigh");
    }

    //get name and age
    @Override
    public String getName() {
    	return name;
    }
	
    @Override
    public int getAge() {
    	return age;
    }

    //clone the horse
    @Override
    public Object clone() {
    	return new Horse(name, age, species, color);
    }

    //compare if both obj have equal content or adress
    @Override
    public boolean equals(Object obj) {
    	if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Horse)) {
            return false;
        }
        Horse other = (Horse) obj;
        if(age==other.age && Objects.equals(name, other.name) && Objects.equals(species, other.species) && Objects.equals(color, other.color)) {
        	return true;
        }
		return false;
    }
	

    @Override
    public String toString() {
    	return String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s", name, age, species, color);
    }

 
}
