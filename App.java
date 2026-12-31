package parking;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(3);

        while (true) {
            System.out.println("\n--- SMART PARKING SYSTEM ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. View Top Vehicle (Stack)");
            System.out.println("4. View All Vehicles (Doubly List - Front)");
            System.out.println("5. View Vehicles in Reverse (Doubly List - Back)");
            System.out.println("6. View Waiting List (Linked List)");
            System.out.println("7. Search Vehicle");
            System.out.println("8. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 8) {
                System.out.println("Thank You! Exiting...");
                break;
            }

            switch (ch) {
                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String num = sc.nextLine();
                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();
                    lot.parkVehicle(num, owner);
                    break;
                case 2:
                    lot.removeVehicle();
                    break;
                case 3:
                    lot.viewTopVehicle();
                    break;
                case 4:
                    lot.viewAllVehicles();
                    break;
                case 5:
                    lot.viewReverse();
                    break;
                case 6:
                    lot.viewWaitingList();
                    break;
                case 7:
                    System.out.print("Enter Vehicle Number to Search: ");
                    String s = sc.nextLine();
                    lot.searchVehicle(s);
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
        sc.close();
    }
}