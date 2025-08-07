package ArrayList_Project;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Hotel> hotelList = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Hotel Management Menu ---");
            System.out.println("1. Insert Hotel");
            System.out.println("2. Display All Hotels");
            System.out.println("3. Search Hotel by Name");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Hotel Name: ");
                    String name = sc.next();
                    boolean exists = false;
                    for (Hotel h : hotelList) {
                        if (h.hotelname.equalsIgnoreCase(name)) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Hotel with this name already exists. Duplicate not allowed.");
                    } else {
                        System.out.print("Enter Owner Name: ");
                        String owner = sc.next();
                        System.out.print("Enter Number of Servants: ");
                        String servent = sc.next();
                        System.out.print("Enter Product 1: ");
                        String product1 = sc.next();
                        System.out.print("Enter Product 2: ");
                        String product2 = sc.next();
                        System.out.print("Enter Profit: ");
                        String profit = sc.next();
                        System.out.print("Enter Loss: ");
                        String loss = sc.next();

                        Hotel newHotel = new Hotel(name, owner, servent, product1, product2, profit, loss);
                        hotelList.add(newHotel);
                        System.out.println("Hotel inserted successfully.");
                    }
                    break;

                case 2:
                    if (hotelList.isEmpty()) {
                        System.out.println("⚠️  No hotels to display.");
                    } else {
                        System.out.println("\nList of Hotels:");
                        System.out.format("%-12s %-15s %-10s %-15s %-15s %-8s %-8s\n",
                                "HotelName", "OwnerName", "Servants", "Product 1", "Product 2", "Profit", "Loss");
                        System.out.println("------------------------------------------------------------------------------------");
                        for (Hotel h : hotelList) {
                            h.display();
                        }
                    }
                    break;

                case 3:
                    if (hotelList.isEmpty()) {
                        System.out.println("No data to search. Please insert hotels first.");
                    } else {
                        System.out.print("Enter hotel name to search: ");
                        String searchName = sc.next();
                        boolean found = false;
                        for (Hotel h : hotelList) {
                            if (h.hotelname.equalsIgnoreCase(searchName)) {
                                System.out.println("\nSearch Result:");
                                System.out.format("%-12s %-15s %-10s %-15s %-15s %-8s %-8s\n",
                                        "HotelName", "OwnerName", "Servants", "Product 1", "Product 2", "Profit", "Loss");
                                System.out.println("------------------------------------------------------------------------------------");
                                h.display();
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("No hotel found with the name: " + searchName);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Program Terminated. Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please select between 1 to 4.");
            }
        }
    }
}
