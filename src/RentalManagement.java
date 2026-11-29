import java.util.ArrayList;
import java.util.Scanner;

public class RentalManagement {

    private ArrayList<Vehicle> fleet;


    public RentalManagement() {
        this.fleet = new ArrayList<>();

        this.fleet.add(new Vehicle("Camry", "Toyota"));
        this.fleet.add(new Vehicle("Taurus", "Ford"));
        this.fleet.add(new Vehicle("Accord", "Honda"));
    }


    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null || vehicle.getName() == null || vehicle.getName().isBlank() || vehicle.getBrand() == null || vehicle.getBrand().isBlank()) {
            System.out.println("The vehicle is not valid.");
            return;
        }

        this.fleet.add(vehicle);
    }

    public void addVehicleMenu() {
        Main.clearConsoleMessages();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter vehicle name: ");
        String name = scanner.nextLine();

        System.out.print("Enter vehicle brand: ");
        String brand = scanner.nextLine();

        addVehicle(new Vehicle(name, brand));
        System.out.print("Vehicle added successfully, press Enter to return.");
        scanner.nextLine();

        Main.agentPage();

    }

    public void searchByName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Invalid name.");
            return;
        }

        System.out.println("\n--- Search Results by Name: \"" + name + "\" ---");

        boolean found = false;
        for (Vehicle vehicle : fleet) {
            if (vehicle.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(vehicle);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles found matching name: " + name);
        }

    }

    public void searchByBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            System.out.println("Invalid brand.");
            return;
        }

        System.out.println("\n--- Search Results by Brand: \"" + brand + "\" ---");

        boolean found = false;
        for (Vehicle vehicle : fleet) {
            if (vehicle.getBrand().toLowerCase().contains(brand.toLowerCase())) {
                System.out.println(vehicle);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles found matching brand: " + brand);
        }

    }

    public void displayAvailableVehicles() {
        Main.clearConsoleMessages();
        Scanner scanner = new Scanner(System.in);

        boolean found = false;

        System.out.println("\n--- Available Vehicles ---");

        for (int i = 0; i < fleet.size(); i++) {
            Vehicle vehicle = fleet.get(i);

            if (vehicle.isAvailable()) {
                found = true;
                System.out.println((i + 1) + ". " + vehicle);
            }
        }

        if (!found) {
            System.out.println("No vehicles are currently available for rent, press Enter to return.");
        } else {
            System.out.println("press Enter to return.");
        }

        scanner.nextLine();
        Main.agentPage();

    }

    public void rentVehicle(String vehicleName) {
        for (Vehicle vehicle : fleet) {

            if (vehicle.getName().equalsIgnoreCase(vehicleName)) {
                if (!vehicle.isAvailable()) {
                    System.out.println(vehicle.getBrand() + " " + vehicle.getName() + " is already rented.");
                    return;
                }
                vehicle.setAvailable(false);
                System.out.println("The " + vehicle.getBrand() + " " + vehicle.getName() + " has been successfully rented!");
                return;
            }
        }

        System.out.println("Vehicle " + vehicleName + " not found in the fleet.");
    }

    public void returnVehicle(String vehicleName) {
        for (Vehicle vehicle : fleet) {
            if (vehicle.getName().equalsIgnoreCase(vehicleName)) {
                if (vehicle.isAvailable()) {
                    System.out.println(vehicle.getBrand() + " " + vehicle.getName() + " is already available (not rented).");
                    return;
                }
                vehicle.setAvailable(true);
                System.out.println("The " + vehicle.getBrand() + " " + vehicle.getName() + " vehicle has been successfully returned, and its status is now set to available.");
                return;
            }
        }
        System.out.println("Vehicle " + vehicleName + " not found in the fleet.");
    }

    public ArrayList<Vehicle> getFleet() {
        return fleet;
    }
}
