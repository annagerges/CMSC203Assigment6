/*
 * Class: CMSC 203
 * Instructor: Husien Aygun
 * Description: Managing every person working in the circus
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
public abstract class Person {
    private String name;
    private int age;
    private int yearsWorked;

    public Person(String name, int age, int yearsWorked) {
        this.name = name;
        this.age = age;
        this.yearsWorked = yearsWorked;
     }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getYearsWorked() {
        return yearsWorked;
    }

}