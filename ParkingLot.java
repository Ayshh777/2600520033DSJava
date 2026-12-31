package parking;

import java.util.Stack;
import java.util.LinkedList;

public class ParkingLot {
    int capacity;
    Stack<Vechicle> stack;
    LinkedList<Vechicle> waitingList;
    LinkedList<Vechicle> doublyList;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        stack = new Stack<>();
        waitingList = new LinkedList<>();
        doublyList = new LinkedList<>();
    }

    void parkVehicle(String number, String owner) {
        Vechicle v = new Vechicle(number, owner);
        if (stack.size() < capacity) {
            stack.push(v);
            doublyList.addLast(v);
            System.out.println("Vehicle Parked: " + v);
        } else {
            waitingList.addLast(v);
            System.out.println("Parking Full! Added to Waiting List: " + v);
        }
    }

    void removeVehicle() {
        if (stack.isEmpty()) {
            System.out.println("Parking is Empty!");
            return;
        }
        Vechicle v = stack.pop();
        doublyList.remove(v);
        System.out.println("Vehicle Removed: " + v);

        if (!waitingList.isEmpty()) {
            Vechicle next = waitingList.removeFirst();
            stack.push(next);
            doublyList.addLast(next);
            System.out.println("Waiting Vehicle Parked Now: " + next);
        }
    }

    void viewTopVehicle() {
        if (stack.isEmpty()) System.out.println("Parking is Empty!");
        else System.out.println("Top Vehicle (Stack): " + stack.peek());
    }

    void viewAllVehicles() {
        if (doublyList.isEmpty()) System.out.println("No Vehicles Parked!");
        else {
            System.out.println("All Vehicles - Front to Back:");
            for (Vechicle v : doublyList) System.out.println(v);
        }
    }

    void viewReverse() {
        if (doublyList.isEmpty()) System.out.println("No Vehicles Parked!");
        else {
            System.out.println("All Vehicles - Back to Front:");
            for (int i = doublyList.size() - 1; i >= 0; i--) {
                System.out.println(doublyList.get(i));
            }
        }
    }

    void viewWaitingList() {
        if (waitingList.isEmpty()) System.out.println("Waiting List is Empty!");
        else {
            System.out.println("Waiting List:");
            for (Vechicle v : waitingList) System.out.println(v);
        }
    }

    void searchVehicle(String number) {
        for (Vechicle v : doublyList) {
            if (v.number.equals(number)) {
                System.out.println("Vehicle Found: " + v);
                return;
            }
        }
        for (Vechicle v : waitingList) {
            if (v.number.equals(number)) {
                System.out.println("Vehicle Found in Waiting List: " + v);
                return;
            }
        }
        System.out.println("Vehicle Not Found!");
    }
}