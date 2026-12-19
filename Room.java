public class Room {

    int roomNumber;
    String category;
    double price;
    boolean isAvailable;

    // Constructor
    Room(int roomNumber, String category, double price) {

        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }

    // Display Room Details
    void displayRoom() {

        System.out.println("Room Number: " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Price: Rs. " + price);
        System.out.println("Availability: " + isAvailable);

        System.out.println("------------------------");
    }
}