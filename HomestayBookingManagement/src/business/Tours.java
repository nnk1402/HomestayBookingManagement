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
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import tool.*;
import model.*;

/**
 *
 * @author ADMIN
 */
public class Tours extends ArrayList<Tour> implements Workable<Tour>{
    private String pathFile = "Tours.txt";
    private boolean isSave = true;
    
    HomeStays hotel = new HomeStays(null);

    public Tours() {
        readFromFile();
    }

    @Override
    public void addNew() {
        String tourId = null;
        boolean checker = true; //Tạo 1 biến để hứng giá trị trả về của hàm kiểm tra logic, tránh việc gọi lại hàm
        for (int i = 0; i < 3; i++){
            tourId = Inputter.inputAndCheck("Enter the tourID (Txxxxx): ",Acceptable.TOUR_ID , "Data is invalid !. Re-enter ...", false);
            if (tourId == null) return;
            if ((checker = existTourId(tourId))) System.out.println("This tour ID has existed");
            else break;
        }
        if (checker) return;
        
        String tourName = Inputter.inputAndCheck("Enter the tour name: ", null, "Data is invalid !. Re-enter ...", false);
        if (tourName == null) return;
        
        String price = Inputter.inputAndCheck("Enter the price: ", Acceptable.INTEGER, "Price must be greater than 0", false);
        if (price == null) return;
        
        String homeId = null;
        for (int i = 0; i < 3; i++){
            homeId = Inputter.inputAndCheck("Enter home ID (HSxxxx): ", Acceptable.HOME_ID, "Data is invalid !. Re-enter ...", false);
            if (homeId == null) return;
            if (!(checker = hotel.isValidHomeId(homeId))) System.out.println("This home ID does not exist");
            else break;
        }
        if (!checker) return;
        LocalDate departureDate = null;
        LocalDate endDate = null;
        int count = 0;
        do{
            departureDate = Reformatter.departureDateInputter("Enter departure date (Day/Month/Year): ", false);
            if (departureDate == null) return;

            endDate = Reformatter.endDateInputter("Enter end date (Day/Month/Year): ", departureDate, false);
            if (endDate == null) return;
        }
        //Để null thì không cần check trùng tourId
        while(!(checker = isValidDate(departureDate, endDate, homeId, null)) && ++count<3);
        if (!checker && count == 3) return;
        String time = timeGenerate(departureDate, endDate);
        
        String numberOfTourist = null;
        for (int i = 0; i < 3; i++){
            numberOfTourist = Inputter.inputAndCheck("Enter number of tourists: ", Acceptable.INTEGER, "number of tourists must be greater than 0", false);
            if (numberOfTourist == null) return;
            if ((checker = hotel.exceedTourist(homeId, Integer.parseInt(numberOfTourist)))) System.out.println("Number of tourists exceeds the allowed capacity");
            else break;
        }
        if (checker) return;
        
        boolean booking = (Integer.parseInt(numberOfTourist) > 0) ? true : false;
        
        this.add(new Tour(tourId, tourName, time, Integer.parseInt(price), homeId, departureDate, endDate, Integer.parseInt(numberOfTourist), booking));
        isSave = false;
        System.out.println("SUCCESSFULLY!!!");
    }

    @Override
    public void update() {
        String tourId = null;
        boolean checker = true; //Tạo 1 biến để hứng giá trị trả về của hàm kiểm tra logic, tránh việc gọi lại hàm
        int index = 0;
        for (int i = 0; i < 3; i++){
            tourId = Inputter.inputAndCheck("Enter the tourID (Txxxxx): ",Acceptable.TOUR_ID , "Data is invalid !. Re-enter ...", false);
            if (tourId == null) return;
            if ((index = searchById(tourId)) == -1){
                System.out.println("This tour does not exist!");
                if (i == 2) return;
            }
            else break;
        }
        
        String tourName = Inputter.inputAndCheck("Enter the tour name: ", null, "Data is invalid !. Re-enter ...", true);
        if (tourName == null) return;
        if (!tourName.isEmpty()) this.get(index).setTourName(tourName);
        
        String price = Inputter.inputAndCheck("Enter the price: ", Acceptable.INTEGER, "Price must be greater than 0", true);
        if (price == null) return;
        if (!price.isEmpty()) this.get(index).setPrice(Integer.parseInt(price));
        
        String homeId = null;
        for (int i = 0; i < 3; i++){
            homeId = Inputter.inputAndCheck("Enter home ID (HSxxxx): ", Acceptable.HOME_ID, "Data is invalid !. Re-enter ...", true);
            if (homeId.isEmpty()) break;
            if (homeId == null) return;
            if (!(checker = hotel.isValidHomeId(homeId))) System.out.println("This home ID does not exist");
            else{
                this.get(index).setHomeId(homeId);
                break;
            }
        }
        if (!checker && !homeId.isEmpty()) return;
       
        LocalDate departureDate = null;
        LocalDate endDate = null;
        int count = 0;
        do{
            departureDate = Reformatter.departureDateInputter("Enter departure date (Day/Month/Year): ", true);
            if (departureDate == null) return;

            endDate = Reformatter.endDateInputter("Enter end date (Day/Month/Year): ", this.get(index).getDepartureDate(), true);
            if (endDate == null) return; 
        }
        while(!(checker = isValidDate(departureDate, endDate, this.get(index).getHomeId(), this.get(index).getTourId())) && ++count<3);
        if (!checker && count == 3) return;
        if (!departureDate.isEqual(LocalDate.of(1, 1, 1))) this.get(index).setDepartureDate(departureDate);
        if (!endDate.isEqual(LocalDate.of(1, 1, 1))) this.get(index).setEndDate(endDate);
        this.get(index).setTime(timeGenerate(this.get(index).getDepartureDate(), this.get(index).getEndDate()));
        
        String numberOfTourist = null;
        for (int i = 0; i < 3; i++){
            numberOfTourist = Inputter.inputAndCheck("Enter number of tourists: ", Acceptable.INTEGER, "number of tourists must be greater than 0", true);
            if  (numberOfTourist.isEmpty()) break;
            if (numberOfTourist == null) return;
            if ((checker = hotel.exceedTourist(this.get(index).getHomeId(), Integer.parseInt(numberOfTourist)))) System.out.println("Number of tourists exceeds capacity");
            else break;
        }
        if (checker && !numberOfTourist.isEmpty()) return;
        if (!numberOfTourist.isEmpty()) this.get(index).setNumberOfTourist(Integer.parseInt(numberOfTourist));
        isSave = false;
        System.out.println("UPDATE SUCCESSFULLY!!!");
    }

    @Override
    public void showAll() {
        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.println("| ID     | Tour Name         | Time            | Price | HomeID | Dep. Date  | End Date   | Num | Status |");
        System.out.println("----------------------------------------------------------------------------------------------------------");
        for (Tour x : this){
            System.out.println(String.format("| %-6s | %-17s | %-15s | %-5d | %-6s | %-10s | %-10s | %-3d | %-6s |", x.getTourId(), x.getTourName(), x.getTime(), x.getPrice(), x.getHomeId(), x.getDepartureDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), x.getEndDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), x.getNumberOfTourist(), x.isBooking()));

        }
        System.out.println("----------------------------------------------------------------------------------------------------------");
    }

    @Override
    public int searchById(String TourId) {
        int index = -1;
        for (Tour x : this){
            index++;
            if (x.getTourId().equals(TourId)) return index;
        }
        return -1;
    }

    @Override
    public void readFromFile() {
        try {
            File f = new File(pathFile);
            if (!f.exists()){
                System.out.println("Cannot read data from " + pathFile + ". Please check it");
                return;
            }
            //FileInputStream: đọc dữ liệu thô từ file
            //InputStreamReader: giúp chuyển đổi luồng dữ liệu byte thành luồng ký tự dựa trên StandardCharsets nhất định
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_16LE));
            String temp = "";
            while ((temp = br.readLine()) != null){
                Tour t = dataToObject(temp);
                if (t != null) this.add(t);
            }
            br.close();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Tours.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Tour.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void saveToFile() {
        if (isSave) return;
        FileUtils.saveToFile(this, pathFile);
        System.out.println("TOURS LIST SAVED SUCCESSFULLY");
        isSave = true;
    }

    @Override
    public Tour dataToObject(String str) {
        String[] words = str.split(",");
        //sử dụng replace("\uFEFF", "") để xóa bỏ ký tự bom ẩn vì file.txt sử dụng encoding UTF-16 LE
        Tour a = new Tour(words[0].replace("\uFEFF", ""), words[1], words[2], Integer.parseInt(words[3]), words[4], LocalDate.parse(words[5].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")), LocalDate.parse(words[6].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")), Integer.parseInt(words[7]), words[8].equalsIgnoreCase("false") ? false : true);
        return a;
    }
    
    public boolean existTourId(String s){
        for (Tour t : this){
            if (t.getTourId().equalsIgnoreCase(s)) return true;
        }
        return false;
    }
    
    //Hàm tự động tạo thời gian du lịch dựa trựa trên ngày khởi hành và ngày kết thúc
    public String timeGenerate(LocalDate departureDate, LocalDate endDate){
        int distance = (int)ChronoUnit.DAYS.between(departureDate, endDate);
        if (distance == 1) return distance + " day";
        if (distance == 2) return distance + " days " + (distance - 1) + " night";
        else return distance + " days " + (distance - 1) + " nights";
    }
    
    public void listTheEarlierTours(){
        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.println("| ID     | Tour Name         | Time            | Price | HomeID | Dep. Date  | End Date   | Num | Status |");
        System.out.println("----------------------------------------------------------------------------------------------------------");
        for (Tour x : this){
            if (x.getDepartureDate().isBefore(LocalDate.now())) System.out.println(String.format("| %-6s | %-17s | %-15s | %-5d | %-6s | %-10s | %-10s | %-3d | %-6s |", x.getTourId(), x.getTourName(), x.getTime(), x.getPrice(), x.getHomeId(), x.getDepartureDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), x.getEndDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), x.getNumberOfTourist(), x.isBooking()));
        }
        System.out.println("----------------------------------------------------------------------------------------------------------");
    }
    
    public void listTotalBookingAmount(){
        ArrayList<Tour> clone = new ArrayList<>();
        for (Tour x : this){
            if (x.getDepartureDate().isAfter(LocalDate.now())) clone.add(x);
        }
        clone.sort((a, b) -> {
            return Integer.compare(b.getNumberOfTourist() * b.getPrice(), a.getNumberOfTourist() * a.getPrice());
        });
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("| ID     | Tour Name           | Dep. Date  | Price | Num | Total Amount       |");
        System.out.println("--------------------------------------------------------------------------------");
        for (Tour x : clone){
            System.out.println(String.format("| %-6s | %-19s | %-10s | %-5d | %-3d | %-18d |", x.getTourId(), x.getTourName(), x.getDepartureDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), x.getPrice(), x.getNumberOfTourist(), x.getPrice() * x.getNumberOfTourist()));       
        }
        System.out.println("--------------------------------------------------------------------------------");
    }
    
    public Tour getByTourId(String s){
        for (Tour x : this){
            if (x.getTourId().equals(s)) return x;
        }
        return null;
    }
    
    public int getTotalTouristBooking(String homeId){
        int sum = 0;
        for (Tour x : this){
            if (x.getHomeId().equals(homeId)) sum += x.getNumberOfTourist();
        }
        return sum;
    }
    
    public boolean isSave() {
        return isSave;
    }
    
    //Hàm giúp thay đổi số lượng tourist và quản lý biến booking
    public void changeNumOfTourist(String tourId, int numOfGuest, boolean increase){
        int num = this.get(this.searchById(tourId)).getNumberOfTourist();
        if (increase) {
            this.get(this.searchById(tourId)).setNumberOfTourist(num + numOfGuest);   
            if (num == 0) this.get(this.searchById(tourId)).setBooking(true);
        }
        else{
            if ((num - numOfGuest) == 0) this.get(this.searchById(tourId)).setBooking(false);
            this.get(this.searchById(tourId)).setNumberOfTourist(num - numOfGuest);
        }
        isSave = false;
    }
    
    public boolean isValidDate(LocalDate departureDate, LocalDate endDate, String homeId, String tourId){
        for (Tour x : this){
            if (!x.getHomeId().equals(homeId) || x.getTourId().equals(tourId)) continue;
            if ( ( departureDate.isBefore(x.getEndDate()) || departureDate.isEqual(x.getDepartureDate()) ) && ( endDate.isAfter(x.getDepartureDate()) || endDate.isEqual(x.getEndDate()) ) || departureDate.isEqual(x.getEndDate()) || endDate.isEqual(x.getDepartureDate()) ){
                System.out.println("Can not add new tour in this time");
                return false;
            }
        }
        return true;
    }
}