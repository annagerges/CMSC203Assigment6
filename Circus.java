/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Managing the circus as a whole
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
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    //initialize lists
    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    //add and display buildings
    public void addBuilding(Building build){
    	if(build!=null) {
    		buildings.add(build);
    	}
    }
    
    public void displayAllBuildings() {
    	for(Building building: buildings) {
    		System.out.println(building.toString());
    	}
    }

    //add person and animal
    public void addPerson(Person person) {
    	if(person!=null) {
    		persons.add(person);
    	}
    }

    public void addAnimal(Animal anim) {
    	if(anim!=null) {
    		animals.add(anim);
    	}
    }
    
    //display person and animal
    public void displayAllPersons() {
    	for(Person person: persons) {
    		System.out.println(person.toString());
    	}
    }

    public void displayAllAnimals() {
    	for(Animal animal: animals) {
    		System.out.println(animal.toString());
    		animal.makeSound();
            animal.move();
    	}
    }

    //sort animals by age
    public List<Animal> sortAnimalsByAge() {
    	int minAge;
    	int minIndex;
    	
    	for(int start=0; start<animals.size()-1; start++) {
    		minAge=animals.get(start).getAge();
    		minIndex=start;
    		
    		for(int index=start+1; index<animals.size(); index++) {
    			if(minAge>animals.get(index).getAge()) {
    				minAge=animals.get(index).getAge();
    				minIndex=index;
    			}
    		}
    		
    		Animal temp=animals.get(start);
    		animals.set(start, animals.get(minIndex));
    		animals.set(minIndex, temp);
    	}
		return animals;
    }
    
    //sort animals by name
    public List<Animal> sortAnimalsByName() {
    	String minName;
    	int minIndex;
    	
    	for(int start=0; start<animals.size()-1; start++) {
    		minName=animals.get(start).getName();
    		minIndex=start;
    		
    		for(int index=start+1; index<animals.size(); index++) {
    			if(minName.compareTo(animals.get(index).getName())>0) {
    				minName=animals.get(index).getName();
    				minIndex=index;
    			}
    		}
    		
    		Animal temp=animals.get(start);
    		animals.set(start, animals.get(minIndex));
    		animals.set(minIndex, temp);
    	}
		return animals;
    }

    //search for animal by name
    public Animal searchAnimalByName(String name) {
    	for(Animal animal:animals) {
    		if(animal.getName().equals(name)) {
    			return animal;
    		}
    	}
    	return null;
    }

    //return animals list
	public List<Animal> getAnimals() {
		return animals;
	}
    

}
