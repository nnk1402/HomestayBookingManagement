/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import tool.Reformatter;

/**
 *
 * @author ADMIN
 */
public class Booking{
    private String bookingId, fullName, tourId;
    private LocalDate bookingDate;
    private int numOfGuest;
    private String phone;

    public Booking() {
    }

    public Booking(String bookingId, String fullName, String tourID, LocalDate bookingDate, int numOfGuest, String phone) {
        this.bookingId = bookingId;
        this.fullName = fullName;
        this.tourId = tourID;
        this.bookingDate = bookingDate;
        this.numOfGuest = numOfGuest;
        this.phone = phone;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getFullName() {
        return Reformatter.reformatName(fullName);
    }

    public String getTourId() {
        return tourId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getPhone() {
        return phone;
    }

    public int getNumOfGuest() {
        return numOfGuest;
    }

    public void setNumOfGuest(int numOfGuest) {
        this.numOfGuest = numOfGuest;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setTourId(String tourId) {
        this.tourId = tourId;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%s,%d,%s", bookingId, fullName, tourId, bookingDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), numOfGuest, phone);
    }
}
