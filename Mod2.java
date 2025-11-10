package com.hostel;

class Mod2 {
    public void checkRoomAvailability(int roomsAvailable) {
        try {
            if (roomsAvailable <= 0) {
                throw new Exception("No rooms available!");
            }
            System.out.println("Rooms available: " + roomsAvailable);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
