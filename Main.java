package protein;

import java.util.List;
import java.util.Scanner;

public class Main {
	

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        DonorRegistry registry = new DonorRegistry();
	        boolean running = true;

	        System.out.println("--- Welcome to the Blood Donor Registry ---");

	        while (running) {
	            printMenu();
	            System.out.print("Enter your choice: ");
	            int choice = scanner.nextInt();
	            scanner.nextLine(); 

	            switch (choice) {
	                case 1:
	                    addDonor(scanner, registry);
	                    break;
	                case 2:
	                    viewAllDonors(registry);
	                    break;
	                case 3:
	                    searchByBloodType(scanner, registry);
	                    break;
	                case 4:
	                    ReportGenerator.generateHtmlReport(registry.getAllDonors());
	                    break;
	                case 5:
	                    simulateJdbcCrud();
	                    break;
	                case 0:
	                    registry.saveDonorsToCsv();
	                    running = false;
	                    break;
	                default:
	                    System.out.println("Invalid choice. Please try again.");
	            }
	            System.out.println(); 
	        }

	        System.out.println("Thank you for using the Blood Donor Registry. Goodbye!");
	        scanner.close();
	    }

	    private static void printMenu() {
	        System.out.println("\n--- Menu ---");
	        System.out.println("1. Add New Donor");
	        System.out.println("2. View All Donors");
	        System.out.println("3. Search Donors by Blood Type");
	        System.out.println("4. Generate HTML Report");
	        System.out.println("5. (Demo) Simulate Database Operations");
	        System.out.println("0. Save and Exit");
	    }

	    private static void addDonor(Scanner scanner, DonorRegistry registry) {
	        System.out.println("\n--- Add a New Donor ---");
	        System.out.print("Enter Name: ");
	        String name = scanner.nextLine();
	        System.out.print("Enter Blood Type (e.g., A+, O-, B+): ");
	        String bloodType = scanner.nextLine();
	        System.out.print("Enter Contact Number: ");
	        String contact = scanner.nextLine();
	        System.out.print("Enter City: ");
	        String city = scanner.nextLine();

	        
	        Donor newDonor = new Donor(registry.getNextId(), name, bloodType, contact, city);
	        registry.addDonor(newDonor);
	    }

	    private static void viewAllDonors(DonorRegistry registry) {
	        System.out.println("\n--- List of All Donors ---");
	        List<Donor> donors = registry.getAllDonors();
	        if (donors.isEmpty()) {
	            System.out.println("No donors found in the registry.");
	        } else {
	            donors.forEach(System.out::println);
	        }
	    }

	    private static void searchByBloodType(Scanner scanner, DonorRegistry registry) {
	        System.out.println("\n--- Search for Donors ---");
	        System.out.print("Enter Blood Type to search for: ");
	        String bloodType = scanner.nextLine();

	        List<Donor> results = registry.findDonorsByBloodType(bloodType);
	        System.out.println("\n--- Search Results ---");
	        if (results.isEmpty()) {
	            System.out.println("No donors found with blood type: " + bloodType);
	        } else {
	            results.forEach(System.out::println);
	        }
	    }

	    
	    private static void simulateJdbcCrud() {
	        System.out.println("\n--- Simulating JDBC CRUD Operations ---");
	        System.out.println("This demonstrates the steps without a real database connection.");
	        
	        System.out.println("\n1. Establishing Connection (JDBC)...");
	        System.out.println("   > Connection established.");

	        System.out.println("\n2. CREATE Operation (SQL INSERT)...");
	        System.out.println("   > EXECUTING: INSERT INTO donors (name, blood_type) VALUES ('John Doe', 'O+');");
	        System.out.println("   > 1 row(s) affected.");
	        
	        System.out.println("\n3. READ Operation (SQL SELECT)...");
	        System.out.println("   > EXECUTING: SELECT * FROM donors WHERE blood_type = 'O+';");
	        System.out.println("   > RESULT: [ID: 101, Name: John Doe, Blood Type: O+]");

	        System.out.println("\n4. UPDATE Operation (SQL UPDATE)...");
	        System.out.println("   > EXECUTING: UPDATE donors SET contact = '9876543210' WHERE id = 101;");
	        System.out.println("   > 1 row(s) updated.");
	        
	        System.out.println("\n5. DELETE Operation (SQL DELETE)...");
	        System.out.println("   > EXECUTING: DELETE FROM donors WHERE id = 101;");
	        System.out.println("   > 1 row(s) deleted.");
	        
	        System.out.println("\n6. Closing Connection...");
	        System.out.println("   > Connection closed.");
	        System.out.println("--- Simulation Complete ---");
	    }
	}
	

