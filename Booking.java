public class Booking {

    // Variables
    int bookingId;
    Customer customer;
    Room room;
    String checkInDate;
    String checkOutDate;
    double totalAmount;
    String bookingStatus;

    // Constructor
    Booking(int bookingId, Customer customer, Room room,
            String checkInDate, String checkOutDate, int totalAmount) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = totalAmount;
        this.bookingStatus = "Confirmed";
    }

    // Display Booking Details
    void displayBooking() {

        System.out.println("========== BOOKING DETAILS ==========");

        System.out.println("Booking ID: " + bookingId);

        System.out.println("Customer Name: " + customer.customerName);

        System.out.println("Room Number: " + room.roomNumber);

        System.out.println("Room Category: " + room.category);

        System.out.println("Check-in Date: " + checkInDate);

        System.out.println("Check-out Date: " + checkOutDate);

        System.out.println("Total Amount: Rs. " + totalAmount);

        System.out.println("Booking Status: " + bookingStatus);

        System.out.println("=====================================");
    }
}