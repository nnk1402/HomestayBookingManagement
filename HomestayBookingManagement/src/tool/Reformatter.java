/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Reformatter {
    public static Scanner sc = new Scanner(System.in);
    
    public static LocalDate departureDateInputter(String mess, boolean update){
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int i = 0; i < 3; i++){
            try{
                System.out.print(mess); String input = reformatDate(sc.nextLine().trim());
                if (input.isEmpty() && update) return LocalDate.of(1, 1, 1); //Trong chế độ update nếu người dùng nhấn enter thì trả về ngày 1/1/1 làm tín hiệu bỏ qua update
                LocalDate d = LocalDate.parse(input, fmt);
                if (d.isAfter(LocalDate.now())) return d;
                else System.out.println("Departure Date must be in the future");
            }
            catch (DateTimeParseException e){
                System.out.println("Data is invalid !. Re-enter ...");
            }
        }
        return null; 
    }
    
    public static LocalDate endDateInputter(String mess, LocalDate departureDate, boolean update) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int i = 0; i < 3; i++){
            try{
                System.out.print(mess); String input = reformatDate(sc.nextLine().trim());
                if  (input.isEmpty() && update) return LocalDate.of(1, 1, 1); //Trong chế độ update nếu người dùng nhấn enter thì trả về ngày 1/1/1 làm tín hiệu bỏ qua update
                LocalDate d = LocalDate.parse(input, fmt);         
                if (d.isAfter(departureDate) && !d.isEqual(departureDate)) return d;
                else System.out.println("End date must be after the departure date");
            }
            catch(DateTimeParseException e){
                System.out.println("Data is invalid !. Re-enter ...");
            }
        }
        return null;
    }
    
    public static LocalDate bookingDateInputter(String mess, LocalDate departureDate, boolean update){
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int i = 0; i < 3; i++){
            try{
                System.out.print("Enter Booking Date: "); String input = reformatDate(sc.nextLine().trim());
                if  (input.isEmpty() && update) return LocalDate.of(1, 1, 1); //Trong chế độ update nếu người dùng nhấn enter thì trả về ngày 1/1/1 làm tín hiệu bỏ qua update
                LocalDate d = LocalDate.parse(input, fmt);         
                if (d.isEqual(LocalDate.now()) || d.isBefore(departureDate) && d.isAfter(LocalDate.now())) return d;
                else System.out.println("End date must be before the departure date and in the future");
            }
            catch(DateTimeParseException e){
                System.out.println("Data is invalid !. Re-enter ...");
            }
        }
        return null;
    }
    
    public static String reformatDate(String s){
        if (!s.matches("^\\d{1,2}/\\d{1,2}/\\d{4}$")) return s;
        String[] words = s.split("/");
        if (words[0].length() == 1) words[0] = "0" + words[0];
        if (words[1].length() == 1) words[1] = "0" + words[1];
        return words[0] + "/" + words[1] + "/" + words[2];
    }
    
    public static String reformatName(String s){
        String[] words = s.split(" ");
        String result = "";
        for (String x : words){
            if (!x.isEmpty()) result += x.toUpperCase().charAt(0) + x.toLowerCase().substring(1) + " ";
        }
        return result.trim();
    }
}