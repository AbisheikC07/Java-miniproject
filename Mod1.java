package com.hostel;

class Mod1 {
    private String hostelName;
    private int totalRooms;

    public Mod1(String hostelName, int totalRooms) {
        this.hostelName = hostelName;
        this.totalRooms = totalRooms;
    }

    public void displayDetails() {
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Total Rooms: " + totalRooms);
    }

    public String getHostelName() {
        return hostelName;
    }
}
