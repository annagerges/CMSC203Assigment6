/*
 * Class: CMSC 203

 * Instructor: Husien Aygun
 * Description: Main file where the project runs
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
import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
                    	choice=validateInput(scanner);
                    	

                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        continue;
                    }
                    validInput=true;
                }
   

                //swich statement that depends on choice value
                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        Animal found=circus.searchAnimalByName(searchName);
                        if(found!=null) {
                        	System.out.println("Animal found: \n"+found.toString());
                        }
                        else {
                        	System.out.println("Animal not found.");
                        }
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
        	//if the scanner does not have an integer, clear bad input and raise an Input Mismatch Exception
        	if (!scanner.hasNextInt()) {
        		scanner.next();
        		throw new InputMismatchException("Invalid input");
            }
        	//read integer
        	return scanner.nextInt();
        	
        //throw a Custom Input Mismatch Exception if invalid input was given
        } catch (InputMismatchException e) {
            throw new CustomInputMismatchException("Invalid input. Enter an integer");
        }
    }
    
	
    public static void handleAddAnimal(Circus circus, Scanner scanner) {
    	System.out.println("Select animal type:");
        System.out.println("1. Dog");
        System.out.println("2. Horse");
        System.out.println("3. Bird");
        System.out.println("4. Lion");
        System.out.print("Enter your choice: ");
        
        // Use validateInput method
        int choice = 0;
        boolean validInput = false;

        // Retry until valid input is received
        while (!validInput) {
            try {
            	choice=validateInput(scanner);
            	

            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
                continue;
            }
            validInput=true;
        }
        scanner.nextLine();
        
        //validate input
        if (choice < 1 || choice > 4) {
            System.out.println("Invalid option. Please choose again.");
            return;
        }
        
        //animal info
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = 0;
        validInput = false;
        while (!validInput) {
            try {
                age = validateInput(scanner);
                validInput = true;
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.nextLine();

        System.out.print("Enter species: ");
        String species = scanner.nextLine();

        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        Animal animal = null;
        switch (choice) {
            case 1:
                animal = new Dog(name, age, species, color);
                break;
            case 2:
                animal = new Horse(name, age, species, color);
                break;
            case 3:
                animal = new Bird(name, age, species, color);
                break;
            case 4:
                animal = new Lion(name, age, species, color);
                break;
        }

        circus.addAnimal(animal);
        System.out.println(animal.getClass().getSimpleName() + " added successfully!");
    }

	
    public static void handleAddPerson(Circus circus, Scanner scanner) {
    	System.out.println("Select Person type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");
        System.out.print("Enter your choice: ");
        
        // Use validateInput method
        int choice = 0;
        boolean validInput = false;

        // Retry until valid input is received
        while (!validInput) {
            try {
            	choice=validateInput(scanner);
            	

            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
                continue;
            }
            validInput=true;
        }
        scanner.nextLine();
        
        //validate input
        if (choice < 1 || choice > 2) {
            System.out.println("Invalid option. Please choose again.");
            return;
        }
        
        //person info
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = 0;
        validInput = false;
        while (!validInput) {
            try {
                age = validateInput(scanner);
                validInput = true;
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.nextLine();

        System.out.print("Enter years worked: ");
        int yearsWorked=0;;
        validInput = false;
        while (!validInput) {
            try {
                yearsWorked = validateInput(scanner);
                validInput = true;
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.nextLine();
        
        System.out.println("Enter job: ");
        String job=scanner.nextLine();

        Person person = null;
        switch (choice) {
            case 1:
                person = new Clerk(name, age, yearsWorked, job);
                break;
            case 2: 
            	person=new Acrobatic(name, age, yearsWorked, job);
            	break;

        }

        circus.addPerson(person);
        System.out.println(person.getClass().getSimpleName() + " added successfully!");
    }
    

    public static void handleAddBuilding(Circus circus, Scanner scanner) {
    	System.out.println("Select Building type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");
        System.out.print("Enter your choice: ");
        
        // Use validateInput method
        int choice = 0;
        boolean validInput = false;

        // Retry until valid input is received
        while (!validInput) {
            try {
            	choice=validateInput(scanner);
            	

            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
                continue;
            }
            validInput=true;
            
        }
        scanner.nextLine();
        
        //validate input
        if (choice < 1 || choice > 2) {
            System.out.println("Invalid option. Please choose again.");
            return;
        }
        
        //building info
        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        System.out.print("Enter length: ");
        double length=scanner.nextDouble(); 

        System.out.print("Enter width: ");
        double width=scanner.nextDouble();;

        Building building = null;
        switch (choice) {
            case 1:
                building = new Arena(color, length, width);
                break;
            case 2: 
            	building=new TicketingOffice(color, length, width);
            	break;
            default:
            	System.out.println("Invalid option. Please try again.");
            	return;

        }

        circus.addBuilding(building);
        System.out.println(building.getClass().getSimpleName() + " added successfully!");
    }


    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            
            //validate seatLocation
            while (seatLocation < 1 || seatLocation > 3) {
                System.out.println("Invalid seat location. Please try again.");
                System.out.print("\nEnter your choice: ");
                try {
                    seatLocation = validateInput(scanner);
                } catch (CustomInputMismatchException e) {
                    System.out.println(e.getMessage());
                }
            }
            
            scanner.nextLine();

            //determine seatMultiplier
            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and total price for this batch of tickets
            double pricePerTicket=basePrice*seatMultiplier*(1.0-dayDiscount-customerDiscount-seatDiscount);

            // Add to total amount
            totalAmount+=pricePerTicket*numberOfTickets;

            // Append details of this batch to the ticket details
            StringBuilder discountInfo = new StringBuilder();
            discountInfo.append("Day: ").append(selectedDay);
            
            //add discount information based on day and customer discount
            if (dayDiscount > 0) {
                discountInfo.append(String.format(", Day Discount: %.0f%%", dayDiscount * 100));
            }
            if (customerDiscount > 0) {
                discountInfo.append(String.format(", Customer Discount: %.0f%%", customerDiscount * 100));
            }

            ticketDetails.append(String.format("%d %s $%.2f (%s)%n",
                    numberOfTickets, customerTypeName, pricePerTicket*numberOfTickets, discountInfo.toString()));

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
        }
   
    }
