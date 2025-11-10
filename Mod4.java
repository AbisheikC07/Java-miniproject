package com.hostel;

import java.net.InetAddress;

class Mod4 {
    public void showHostInfo() {
        try {
            InetAddress ip = InetAddress.getLocalHost();
            System.out.println("Local Host Name: " + ip.getHostName());
            System.out.println("Local Host Address: " + ip.getHostAddress());
        } catch (Exception e) {
            System.out.println("Network Error: " + e.getMessage());
        }
    }
}
