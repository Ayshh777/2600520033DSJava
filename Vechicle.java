package parking;

public class Vechicle {
    String number;
    String owner;

    public Vechicle(String number, String owner) {
        this.number = number;
        this.owner = owner;
    }

    public String toString() {
        return number + " - " + owner;
    }
}