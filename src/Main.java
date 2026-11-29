import java.util.Scanner;

public class Main {

    static RentalManagement rentalManagement;

    public static void main(String[] args) {
        rentalManagement = new RentalManagement();
        mainPage();
    }

    public static void clearConsoleMessages() {
        for (int i = 0; i < 50; i++) {
            System.out.println(" ");
        }
    }

    public static void mainPage() {
        Scanner scanner = new Scanner(System.in);
        clearConsoleMessages();

        System.out.println("\n=== Welcome to Vehicle Rental System ===");
        System.out.println("Select your role:");
        System.out.println("1. Agent");
        System.out.println("2. Client");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");

        boolean running;

        do {
            int choice = scanner.nextInt();
            running = false;

            switch (choice) {
                case 1:
                    agentPage();
                    break;
                case 2:
                    clientPage();
                    break;
                case 3:
                    System.out.println("Thank you for using the program, goodbye!");
                    break;
                default:
                    System.out.print("Invalid choice. Please select an option from 1 to 3: ");
                    running = true;

            }
        } while (running);
    }


    public static void agentPage() {
        Scanner scanner = new Scanner(System.in);
        clearConsoleMessages();

        System.out.println("\n--- Agent ---");
        System.out.println("1. Add a New Vehicle");
        System.out.println("2. Display Available Vehicles");
        System.out.println("3. Search for a Vehicle");
        System.out.println("4. Rent a Vehicle");
        System.out.println("5. Return a Vehicle");
        System.out.println("6. Back to Main Menu");
        System.out.print("Enter your choice: ");

        boolean running;

        do {
            int choice = scanner.nextInt();
            running = false;

            switch (choice) {
                case 1:
                    rentalManagement.addVehicleMenu();
                    break;
                case 2:
                    rentalManagement.displayAvailableVehicles();
                    break;
                case 3:
                    agentSearchVehicle();
                    break;
                case 4:
                    agentRentVehicle();
                    break;
                case 5:
                    agentReturnVehicle();
                    break;
                case 6:
                    mainPage();
                    break;
                default:
                    System.out.print("Invalid choice. Please select an option from 1 to 6: ");
                    running = true;
            }
        } while (running);

    }


    public static void clientPage() {
        Scanner scanner = new Scanner(System.in);
        clearConsoleMessages();

        System.out.println("\n--- Client ---");
        System.out.println("1. Search for a Vehicle by name");
        System.out.println("2. Search for a Vehicle by brand");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        boolean running;

        do {
            int choice = scanner.nextInt();
            scanner.nextLine();
            running = false;

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle name: ");
                    String vehicleName = scanner.nextLine();
                    rentalManagement.searchByName(vehicleName);
                    System.out.println("press Enter to return.");
                    scanner.nextLine();
                    clientPage();
                    break;
                case 2:
                    System.out.print("Enter vehicle Brand: ");
                    String vehicleBrand = scanner.nextLine();
                    rentalManagement.searchByBrand(vehicleBrand);
                    System.out.println("press Enter to return.");
                    scanner.nextLine();
                    clientPage();
                    break;
                case 3:
                    mainPage();
                    break;
                default:
                    System.out.print("Invalid choice. Please select an option from 1 to 3: ");
                    running = true;
            }
        } while (running);

    }

    public static void agentSearchVehicle(){
        Scanner scanner = new Scanner(System.in);
        clearConsoleMessages();

        System.out.println("\n--- Agent ---");
        System.out.println("1. Search for a Vehicle by name");
        System.out.println("2. Search for a Vehicle by brand");
        System.out.println("3. Back to Agent Menu");
        System.out.print("Enter your choice: ");

        boolean running;

        do {
            int choice = scanner.nextInt();
            scanner.nextLine();
            running = false;

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle name: ");
                    String vehicleName = scanner.nextLine();
                    rentalManagement.searchByName(vehicleName);
                    System.out.println("press Enter to return.");
                    scanner.nextLine();
                    agentPage();
                    break;
                case 2:
                    System.out.print("Enter vehicle Brand: ");
                    String vehicleBrand = scanner.nextLine();
                    rentalManagement.searchByBrand(vehicleBrand);
                    System.out.println("press Enter to return.");
                    scanner.nextLine();
                    agentPage();
                    break;
                case 3:
                    agentPage();
                    break;
                default:
                    System.out.print("Invalid choice. Please select an option from 1 to 3: ");
                    running = true;
            }
        } while (running);
    }


    public static void agentRentVehicle(){
        Scanner scanner = new Scanner(System.in);
        clearConsoleMessages();
        System.out.print("Enter vehicle name to rent: ");
        String rentName = scanner.nextLine();

        rentalManagement.rentVehicle(rentName);
        System.out.println("press Enter to return.");
        scanner.nextLine();
        agentPage();
    }


    public static void agentReturnVehicle(){
        Scanner scanner = new Scanner(System.in);
        clearConsoleMessages();
        System.out.print("Enter vehicle name to rent: ");
        String rentName = scanner.nextLine();

        rentalManagement.returnVehicle(rentName);
        System.out.println("press Enter to return.");
        scanner.nextLine();
        agentPage();
    }


}
