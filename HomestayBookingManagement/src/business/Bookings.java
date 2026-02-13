/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Booking;
import tool.*;

/**
 *
 * @author ADMIN
 */
public class Bookings extends ArrayList<Booking> implements Workable<Booking> {
    private String pathFile = "Bookings";
    private boolean isSave = true;
    Tours t = null;
    HomeStays hotel = null;
    
    public Bookings(Tours mainData, HomeStays mainHotelData){
        this.t = mainData;
        this.hotel = mainHotelData;
        readFromFile();
    }

    @Override
    public void addNew() {
        String bookingId = null;
        boolean checker = true; //Tạo 1 biến để hứng giá trị trả về của hàm kiểm tra logic, tránh việc gọi lại hàm
        
        for (int i = 0; i < 3; i++){
            bookingId = Inputter.inputAndCheck("Enter the Booking ID (Bxxxxx): ",Acceptable.BOOKING_ID , "Data is invalid !. Re-enter ...", false);
            if (bookingId == null) return;
            if ((checker = bookingIdDuplicate(bookingId))) System.out.println("This tour ID has existed");
            else break;
        }
        if (checker) return;
        
        String fullName = Inputter.inputAndCheck("Enter your full name: ", Acceptable.NAME, "Name must not be empty and contain number", false);
        if (fullName == null) return;
        
        boolean validater = false; //Biến dùng để kiểm tra nếu tourId được nhập vẫn hợp lệ nhưng bị phạm vào ngày đặt hoặc vượt quá số lượng tourist cho phép
        String tourId = null;
        for (int i = 0; i < 3; i++){
            tourId = Inputter.inputAndCheck("Enter the tourID (Txxxxx): ",Acceptable.TOUR_ID , "Data is invalid !. Re-enter ...", false);
            if (tourId == null) return;
            if (!(checker = t.existTourId(tourId))) {
                System.out.println("Tour ID doesn't existed");
                continue;
            }
            if (t.get(t.searchById(tourId)).getDepartureDate().isBefore(LocalDate.now())) {
                System.out.println("Booking is not allowed because this tour is in the past");
                validater = false;
                continue;
            }
            if (t.get(t.searchById(tourId)).getNumberOfTourist() == hotel.get(hotel.getById(t.getByTourId(tourId).getHomeId())).getMaximumCapacity()){
                System.out.println("Tour's full");
                continue;
            }
            else{
                validater = true;
                break;
            }
        }
        if (!checker || !validater) return;      

        
        LocalDate bookingDate = Reformatter.bookingDateInputter("Enter end date (Day/Month/Year): ", t.getByTourId(tourId).getDepartureDate(), false);
        if (bookingDate == null) return;
        
        String numOfGuest = "";
        int count = 0;
        do{
            numOfGuest = Inputter.inputAndCheck("Enter number of guest: ", Acceptable.INTEGER, "Number of guest must greater than 0 and less than maximum capacity", false);
            if (numOfGuest == null) return;
            if ((checker = hotel.exceedTourist(t.getByTourId(tourId).getHomeId(), (Integer.parseInt(numOfGuest) + t.getByTourId(tourId).getNumberOfTourist())))) System.out.println("Exceed maximum capacity");
        }
        while (checker && ++count < 3);
        if (checker && count == 3) return;
        
        String phoneNumber = Inputter.inputAndCheck("Enter phone number: ", Acceptable.PHONE, "Phone number must start with 0 and contain 10 digits", false);
        if (phoneNumber == null) return;
        this.add(new Booking(bookingId, fullName, tourId, bookingDate, Integer.parseInt(numOfGuest), phoneNumber));
        //Hàm này sẽ thay đổi số lượng khách hàng đồng thời cập nhật biến booking dựa trên số lượng khách hàng
        t.changeNumOfTourist(tourId, Integer.parseInt(numOfGuest), true);
        System.out.println("SUCCESSFULLY!!!");
        isSave = false;
    }
    
    @Override
    public void update() {
        String BookingId = Inputter.inputAndCheck("Enter the Booking ID (Bxxxxx): ",Acceptable.BOOKING_ID , "Data is invalid !. Re-enter ...", false);
        if (BookingId == null) return;
        int index = searchById(BookingId);
        if (index == -1){
            System.out.println("This Booking does not exist!");
            return;
        }
        
        String fullName = Inputter.inputAndCheck("Enter your full name: ", Acceptable.NAME, "Name must not be empty and contain number", true);
        if (fullName == null) return;
        if (!fullName.isEmpty()) this.get(index).setFullName(fullName);
        
        boolean existedTourId = true;
        String tourId = null;
        boolean validater = true; //Biến dùng để kiểm tra nếu tourId được nhập vẫn hợp lệ nhưng bị phạm vào ngày đặt và vượt quá số lượng tourist cho phép
        for (int i = 0; i < 3; i++){
            tourId = Inputter.inputAndCheck("Enter the tourID (Txxxxx): ",Acceptable.TOUR_ID , "Data is invalid !. Re-enter ...", true);
            if (tourId == null) return;
            if (tourId.isEmpty()){
                validater = true;
                break;
            }
            if (!(existedTourId = t.existTourId(tourId))) {
                System.out.println("Tour ID doesn't existed");
                continue;
            }
            if (t.get(t.searchById(tourId)).getDepartureDate().isBefore(LocalDate.now())) {
                System.out.println("Booking is not allowed because this tour is in the past");
                validater = false;
                continue;
            }
            if (t.getByTourId(tourId).getNumberOfTourist() == hotel.get(hotel.getById(t.getByTourId(tourId).getHomeId())).getMaximumCapacity() ) {
                System.out.println("Tour's full");
                validater = false;
                continue;
            }
            else{
                validater = true;
                break;
            }
        }
        if (!existedTourId || !validater) return; 
        if (!tourId.isEmpty()){
            //Giảm số khách du lịch của tour cũ và cập nhật biến booking nếu cần
            t.changeNumOfTourist(this.get(index).getTourId(), this.get(index).getNumOfGuest(), false);
            this.get(index).setTourId(tourId);
            //Tăng số khách du lịch của tour mới và cập nhật biến booking nếu cần
            t.changeNumOfTourist(this.get(index).getTourId(), this.get(index).getNumOfGuest(), true);
        } 
        
        LocalDate bookingDate = Reformatter.bookingDateInputter("Enter end date (Day/Month/Year): ", t.getByTourId(this.get(index).getTourId()).getDepartureDate(), true);
        if (bookingDate == null) return;
        if (!bookingDate.isEqual(LocalDate.of(1, 1, 1))) this.get(index).setBookingDate(bookingDate);
        
        int count = 0;
        String numOfGuest = "";
        boolean exceedTourist = false;
        do{
            numOfGuest = Inputter.inputAndCheck("Enter number of guest: ", Acceptable.INTEGER, "Number of guest must greater than 0 and less than maximum capacity", true);
            if (numOfGuest == null) return;
            if (numOfGuest.isEmpty()) break;
            // Khi update booking, tổng khách hiện tại đã bao gồm số khách cũ của booking này,
            // nên cần trừ số khách cũ trước khi cộng số khách mới để tránh sai sót dữ liệu
            if (Integer.parseInt(numOfGuest) == 0){
                System.out.println("Invalid number of guests");
                continue;
            }
            if ((exceedTourist = hotel.exceedTourist(t.getByTourId(this.get(index).getTourId()).getHomeId(), (Integer.parseInt(numOfGuest) + t.getByTourId(this.get(index).getTourId()).getNumberOfTourist() - this.get(index).getNumOfGuest())))) System.out.println("Exceed maximum capacity");
        }
        while (( exceedTourist || numOfGuest.equals("0") ) && ++count < 3);
        if (exceedTourist && count == 3) return;
        if (!numOfGuest.isEmpty()){
            t.changeNumOfTourist(this.get(index).getTourId(), this.get(index).getNumOfGuest(), false); //Trừ đi số khách hàng cũ trong numberOfGuest của tour
            this.get(index).setNumOfGuest(Integer.parseInt(numOfGuest)); //Cập nhật số khách hàng mới
            t.changeNumOfTourist(this.get(index).getTourId(), this.get(index).getNumOfGuest(), true); //Cộng số khách hàng mới vào numberOfGuest của tour
        }
        
        String phoneNumber = Inputter.inputAndCheck("Enter phone number: ", Acceptable.PHONE, "Phone number must start with 0 and contain 10 digits", true);
        if (phoneNumber == null) return;
        if (!phoneNumber.isEmpty()) this.get(index).setPhone(phoneNumber);
        System.out.println("Update successfully");
        isSave = false;
    }
    
    @Override
    public void showAll() {
        String name = Inputter.inputAndCheck("Enter tourist name: ", Acceptable.NAME, "Name must not be empty", false);
        if (name == null) return;
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("| BookingID  | Full Name                 | TourID      | BookingDate | Guests | Phone        |");
        for (Booking x : this){
            if (x.getFullName().contains(Reformatter.reformatName(name))) System.out.println(String.format("| %-10s | %-25s | %-11s | %-11s | %-6d | %-12s |", x.getBookingId(), Reformatter.reformatName(x.getFullName()), x.getTourId(), x.getBookingDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), x.getNumOfGuest(), x.getPhone()));
        }
        System.out.println("----------------------------------------------------------------------------------------------");
    }
    
    @Override
    public int searchById(String s) {
        int index = -1;
        for (Booking x : this){
            index++;
            if (x.getBookingId().equals(s)) return index;
        }
        return -1;
    }
    
    @Override
    public void readFromFile() {
        BufferedReader br = null;
        try {
            File f = new File(pathFile);
            if (!f.exists()) return;
            br = new BufferedReader(new InputStreamReader( new FileInputStream(f), StandardCharsets.UTF_16LE));
            String temp = "";
            try {
                while ((temp = br.readLine()) != null){
                    Booking x = dataToObject(temp);
                    this.add(x);
                }
            } catch (IOException ex) {
                Logger.getLogger(Bookings.class.getName()).log(Level.SEVERE, null, ex);
            }
        } 
        catch (FileNotFoundException ex) {
            Logger.getLogger(Bookings.class.getName()).log(Level.SEVERE, null, ex);
        } 
        finally {
            try {
                br.close();
            }
            catch (NullPointerException ex){}
            catch (IOException ex) {
                Logger.getLogger(Bookings.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    public void saveToFile() {
        if (isSave) return;
        FileUtils.saveToFile(this, pathFile);
        System.out.println("BOOKING LIST SAVED SUCCESSFULLY");
        isSave = true;
    }
    
    @Override
    public Booking dataToObject(String s){
        String[] words = s.split(",");
        return new Booking(words[0].replace("\uFEFF", ""), words[1], words[2], LocalDate.parse(words[3], DateTimeFormatter.ofPattern("dd/MM/yyyy")), Integer.parseInt(words[4]), words[5]);
    }
    
    public void removeBooking(){
        String bookingId = Inputter.inputAndCheck("Enter the Booking ID (Bxxxxx): ",Acceptable.BOOKING_ID , "Data is invalid !. Re-enter ...", false);
        if (bookingId == null) return;
        int index = searchById(bookingId);
        if (index ==  -1){
            System.out.println("This booking does not exist!");
            return;
        }
        t.changeNumOfTourist(this.get(index).getTourId(), this.get(index).getNumOfGuest(), false);
        this.remove(index);
        isSave = false;
        System.out.println("DELETE SUCCESSFULLY!!!");
        isSave = false;
    }
    
    public boolean bookingIdDuplicate(String Id){
        for (Booking x : this){
            if (x.getBookingId().equals(Id)) return true;
        }
        return false;
    }
    
    public boolean isSave() {
        return isSave;
    }
}