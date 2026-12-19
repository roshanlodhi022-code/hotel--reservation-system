public class main {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("     HOTEL RESERVATION SYSTEM");
        System.out.println("=================================");


        // 1. Customer Object

        Customer c1 = new Customer(
            101,
            "Roshan",
            "9876543210",
            "roshan@gmail.com"
        );

        System.out.println("\n----- CUSTOMER DETAILS -----");

        c1.displayCustumer();


        // 2. Room Objects

        Room r1 = new Room(101, "Standard", 1000);
        Room r2 = new Room(102, "Deluxe", 2000);
        Room r3 = new Room(103, "Suite", 4000);


        // 3. Hotel Object

        Hotel hotel = new Hotel();

        hotel.addRoom(r1);
        hotel.addRoom(r2);
        hotel.addRoom(r3);


        // Display All Rooms

        System.out.println("\n----- ALL HOTEL ROOMS -----");

        hotel.displayAllRooms();


        // Search Available Rooms

        System.out.println("\n----- AVAILABLE ROOMS -----");

        hotel.searchAvailableRooms();


        // Search By Category

        System.out.println("\n----- SEARCH DELUXE ROOM -----");

        hotel.searchByCategory("Deluxe");


        // 4. Book Room

        System.out.println("\n----- ROOM BOOKING -----");

        if (r2.isAvailable) {

            hotel.bookRoom(102);


            // 5. Booking Object

            Booking b1 = new Booking(
                501,
                c1,
                r2,
                "20-12-2026",
                "22-12-2026",
                4000
            );

            b1.displayBooking();

        } else {

            System.out.println("Room is not available!");

        }


        // Check Availability Again

        System.out.println("\n----- UPDATED ROOM STATUS -----");

        hotel.displayAllRooms();


        System.out.println("\nThank You for Visit Using Our Hotel!");
    }
}