/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.HomeStay;

/**
 *
 * @author ADMIN
 */
public class HomeStays extends ArrayList<HomeStay>{
    private String pathFile = "Homestays.txt";
    Tours t = null;

    public HomeStays(Tours mainData) {
        readFromFile();
        this.t = mainData;
    }
    
    public void showAll(){
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("| HomeID | Home Name                 | RoomNumber | Address                                                                          | Max Capacity     |");
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
        for (HomeStay x : this){
            System.out.println(x);
        }
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    
    public void statisticBookHomeStay(){
        System.out.println("---------------------------------------------");
        System.out.println("| Home Name                 | Number_Tourist|");
        System.out.println("---------------------------------------------");
        for (HomeStay x : this){
            System.out.println(String.format("| %-25s | %-13d |", x.getHomeName(), t.getTotalTouristBooking(x.getHomeID())));
        }
        System.out.println("---------------------------------------------");
        
    }
    
    public void readFromFile(){
        BufferedReader br = null;
        try {
            File f = new File(pathFile);
            if (!f.exists()){
                System.out.println("File " + pathFile + " not found");
                return;
            }
            br = new BufferedReader(new InputStreamReader( new FileInputStream(f), StandardCharsets.UTF_16LE));
            String temp = "";
            try {
                while ((temp = br.readLine()) != null){
                    HomeStay x = dataToObject(temp);
                    this.add(x);
                }
            } catch (IOException ex) {
                Logger.getLogger(HomeStays.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (FileNotFoundException ex) {
            Logger.getLogger(HomeStays.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                br.close();
            } catch (IOException ex) {
                Logger.getLogger(HomeStays.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    public HomeStay dataToObject(String text){
        String[] words = text.split("-");
        words[0] = words[0].replace("\uFEFF", "");
        String homeId = words[0];
        String homeName = words[1];
        int roomNumber = Integer.parseInt(words[2]);
        String address = words[3];
        int maximumCapacity = Integer.parseInt(words[4]);
        return new HomeStay(homeId, homeName, roomNumber, address, maximumCapacity);
    }
    
    public boolean isValidHomeId(String HomeId){
        for (HomeStay x : this){
            if (x.getHomeID().equals(HomeId)) return true;
        }
        return false;
    }
    
    public boolean exceedTourist(String homeId, int num){
        for (HomeStay x : this){
            if (x.getHomeID().equals(homeId)) return num > x.getMaximumCapacity();
        }
        return true;
    }
    
    public int getById(String homeId){
        int index = -1;
        for (HomeStay x : this){
            index++;
            if (x.getHomeID().equals(homeId)) return index;
        }
        return -1;
    }

}