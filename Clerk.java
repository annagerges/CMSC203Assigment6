/*
 * Class: CMSC 203
 * Instructor: Husien Aygun
 * Description: Managing a clerk
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
public class Clerk extends Person {
    private String job;

    public Clerk(String name, int age, int yearsWorked, String job) {
       super(name, age, yearsWorked);
       this.job=job;
    }

    public String getJob() {
       return job;
    }

    
    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s", super.getName(), super.getAge(), super.getYearsWorked(), job);      
    }   
     
}
