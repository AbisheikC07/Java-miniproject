package com.hostel;

public class MainUI {
    public static void main(String[] args) {
        System.out.println("=== Hostel Room Allocation System ===");

        // Unit I
        Mod1 obj1 = new Mod1("Green Valley Hostel", 50);
        obj1.displayDetails();

        // Unit II
        Mod2 obj2 = new Mod2();
        obj2.checkRoomAvailability(5);

        // Unit III
        Mod3<String> obj3 = new Mod3<>();
        obj3.addItem("Room 101");
        obj3.addItem("Room 102");
        obj3.displayItems();
        obj3.startThreadDemo();

        // Unit IV
        Mod4 obj4 = new Mod4();
        obj4.showHostInfo();

        // Unit V
        Mod5 obj5 = new Mod5();
        obj5.showGUI();
    }
}
