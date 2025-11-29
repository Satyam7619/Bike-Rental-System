package BikeRentalSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        BikeRentalService manager = new BikeRentalService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Bike Rental System =====");
            System.out.println("1. Add Bike");
            System.out.println("2. Rent Bike");
            System.out.println("3. Return Bike");
            System.out.println("4. Search Bike");
            System.out.println("5. Show All Bikes");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Bike ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Bike Model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter Registration No: ");
                    String regNo = sc.nextLine();

                    System.out.print("Enter Rent Per Hour: ");
                    double rent = sc.nextDouble();

                    manager.addBike(new Bike(id, model, regNo, rent));
                    break;

                case 2:
                    System.out.print("Enter Bike ID to rent: ");
                    int rentId = sc.nextInt();

                    System.out.print("Enter hours to rent: ");
                    int hours = sc.nextInt();

                    manager.rentBike(rentId, hours);
                    break;

                case 3:
                    System.out.print("Enter Bike ID to return: ");
                    int returnId = sc.nextInt();

                    manager.returnBike(returnId);
                    break;

                case 4:
                    System.out.print("Enter Bike ID to search: ");
                    int searchId = sc.nextInt();

                    manager.searchBike(searchId);
                    break;

                case 5:
                    manager.showAllBikes();
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

