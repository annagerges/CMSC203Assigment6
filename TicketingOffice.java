/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Managing the ticketing office building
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
public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    //set size
    @Override
    public void setSize(double length, double width) {
    	this.length=length;
    	this.width=width;
    }

    //get length and width
    @Override
    public double getLength() {
    	return length;
    }

    @Override
    public double getWidth() {
    	return width;
    }
    
    //set and get color
    @Override
    public void setColor(String color) {
    	this.color=color;
    }

    @Override
    public String getColor() {
    	return color;
    }

    //set and get building type
    @Override
    public void setBuildingType(String type) {
    	buildingType=type;
    }

    @Override
    public String getBuildingType() {
    	return buildingType;
    }
    
    //return string w ticketing office info
    @Override
    public String toString() {
    	return String.format("Building Type: %s\nColor: %s\nLength: %.2f\nWidth: %.2f",
                buildingType, color, length, width);
    }

}
