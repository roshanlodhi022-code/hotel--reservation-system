 import java.util.ArrayList;

public class Hotel {

    // Store all rooms
    ArrayList<Room> rooms = new ArrayList<>();

    // Add Room
    void addRoom(Room room) {

        rooms.add(room);

        System.out.println("Room Added Successfully!");
    }

    // Display All Rooms
    void displayAllRooms() {

        System.out.println("========== HOTEL ROOMS ==========");

        for (Room room : rooms) {

            room.displayRoom();
        }
    }

    // Search Available Rooms
    void searchAvailableRooms() {

        System.out.println("====== AVAILABLE ROOMS ======");

        for (Room room : rooms) {

            if (room.isAvailable) {

                room.displayRoom();
            }
        }
    }

    // Search Room By Category
    void searchByCategory(String category) {

        System.out.println("Searching Category: " + category);

        for (Room room : rooms) {

            if (room.category.equalsIgnoreCase(category)
                    && room.isAvailable) {

                room.displayRoom();
            }
        }
    }

    // Book Room
    void bookRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.roomNumber == roomNumber && room.isAvailable) {

                room.isAvailable = false;

                System.out.println("Room Booked Successfully!");

                return;
            }
        }

        System.out.println("Room Not Available!");
    }
} 
    

