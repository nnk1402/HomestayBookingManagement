/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author ADMIN
 */
public class Tour{
    private String tourId, tourName, time;
    private int price;
    private String homeId;
    private LocalDate departureDate, endDate;
    private int numberOfTourist;
    private boolean booking;
    public Tour() {
    }

    public Tour(String tourId, String tourName, String time, int price, String homeId, LocalDate departureDate, LocalDate endDate, int numberOfTourist, boolean booking) {
        this.tourId = tourId;
        this.tourName = tourName;
        this.time = time;
        this.price = price;
        this.homeId = homeId;
        this.departureDate = departureDate;
        this.endDate = endDate;
        this.numberOfTourist = numberOfTourist;
        this.booking = booking;
    }

    public String getTourId() {
        return tourId;
    }

    public String getTourName() {
        return tourName;
    }

    public String getTime() {
        return time;
    }

    public int getPrice() {
        return price;
    }

    public String getHomeId() {
        return homeId;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getNumberOfTourist() {
        return numberOfTourist;
    }
    
    public boolean isBooking() {
        return booking;
    }

    public void setTourID(String tourId) {
        this.tourId = tourId;
    }

    public void setTourName(String tourName) {
        this.tourName = tourName;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setHomeId(String homeId) {
        this.homeId = homeId;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setNumberOfTourist(int numberOfTourist) {
        this.numberOfTourist = numberOfTourist;
    }

    public void setBooking(boolean booking) {
        this.booking = booking;
    }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%d,%s,%s,%s,%d,%s", tourId, tourName, time, price, homeId, departureDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), endDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), numberOfTourist, booking ? "TRUE" : "FALSE");
    }    
}