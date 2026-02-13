package dispatcher;

import business.*;
import tool.Inputter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Tours mainTours = new Tours();
        HomeStays hotel = new HomeStays(mainTours);
        Bookings mainBooking = new Bookings(mainTours, hotel);
        String choice = "1";
        while(choice.matches("^\\d+$")){
            System.out.println("----------- MENU -----------");
            System.out.println("1) Display information");
            System.out.println("2) Add new tour");
            System.out.println("3) Update tour");
            System.out.println("4) Show tours with departure dates before today");
            System.out.println("5) Show total bookings for upcoming tours");
            System.out.println("6) Add new booking");
            System.out.println("7) Delete booking");
            System.out.println("8) Update booking");
            System.out.println("9) Search bookings by name");
            System.out.println("10) View tourist statistics by homestay");
            System.out.println("Others: Quit program");
            System.out.print("Choose an option: ");
            choice = Inputter.option();
            switch(choice){
                case "1":
                    System.out.println("TOURS INFORMATION");
                    mainTours.showAll();
                    System.out.println("HOMESTAY INFORMATION");
                    hotel.showAll();
                    break;
                case "2":
                    mainTours.addNew();
                    break;
                case "3":
                    mainTours.update();
                    break;
                case "4":
                    mainTours.listTheEarlierTours();
                    break;
                case "5":
                    mainTours.listTotalBookingAmount();
                    break;
                case "6":
                    mainBooking.addNew();
                    break;
                case "7":
                    mainBooking.removeBooking();
                    break;
                case "8":
                    mainBooking.update();   
                    break;
                case "9":
                    mainBooking.showAll();
                    break;
                case "10":
                    hotel.statisticBookHomeStay();
                    break;
                default:
                    if (!mainTours.isSave() || !mainBooking.isSave()) {
                        mainTours.saveToFile();
                        mainBooking.saveToFile();
                        System.out.println("DATA SAVED SUCCESSFULLY");
                        return;
                    }
            }   
        }
    }
    
}
