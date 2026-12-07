import java.util.Objects;

/*
 * Class: CMSC 203
 * Instructor: Husien Aygun
 * Description: Class to manage dogs
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    //move and make sound funciton
    @Override
    public void move() {
    	System.out.println(name+" is running.");
    }
	
    @Override
    public void makeSound() {
    	System.out.println(species+"s bark");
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

    //clone dog
    @Override
    public Object clone() {
    	return new Dog(name, age, species, color);
    }

    //test if 2 obj have equal contents or memory adress
    @Override
    public boolean equals(Object obj) {
    	if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Dog)) {
            return false;
        }
        Dog other = (Dog) obj;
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
