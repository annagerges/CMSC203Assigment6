/*
 * Class: CMSC 203


 * Instructor: Husien Aygun
 * Description: Managing the Lions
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
import java.util.Objects;

public class Lion implements Animal {
    //instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    //move and make sound
    @Override
    public void move() {
    	System.out.println(name+" is running.");
    }
	
    @Override
    public void makeSound() {
    	System.out.println(species+"s roar");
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

    //clone lion
    @Override
    public Object clone() {
    	return new Lion(name, age, species, color);
    }

    //compare if 2 obj are equal in content/adress
    @Override
    public boolean equals(Object obj) {
    	if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Lion)) {
            return false;
        }
        Lion other = (Lion) obj;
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
