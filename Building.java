/*
 * Class: CMSC 203
 * Instructor: Husien Aygun
 * Description: Building interface
 * Due: 12/07/26
 * Platform/Compiler: Eclipse IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Anna Gerges
 */
public interface Building {
	
    void setSize(double length, double width);

    double getLength();

    double getWidth();

    void setColor(String color);

    String getColor();

    void setBuildingType(String type);

    String getBuildingType();

}
