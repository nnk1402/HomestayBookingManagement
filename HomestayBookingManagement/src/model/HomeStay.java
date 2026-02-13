/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ADMIN
 */
public class HomeStay {
    private String homeId, homeName;
    private int roomNumber;
    private String address;
    private int maximumCapacity;

    public HomeStay() {
    }

    public HomeStay(String homeId, String homeName, int roomNumber, String address, int maximumCapacity) {
        this.homeId = homeId;
        this.homeName = homeName;
        this.roomNumber = roomNumber;
        this.address = address;
        this.maximumCapacity = maximumCapacity;
    }

    public String getHomeID() {
        return homeId;
    }

    public String getHomeName() {
        return homeName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getAddress() {
        return address;
    }

    public int getMaximumCapacity() {
        return maximumCapacity;
    }

    public void setHomeID(String homeId) {
        this.homeId = homeId;
    }

    public void setHomeName(String homeName) {
        this.homeName = homeName;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMaximumCapacity(int maximumCapacity) {
        this.maximumCapacity = maximumCapacity;
    }
    
    @Override
    public String toString() {
        return String.format(
            "%-8s | %-25s | %-10d | %-80s | %-20d", homeId, homeName, roomNumber, address, maximumCapacity);
    }
}