/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tool;

/**
 *
 * @author ADMIN
 */
public interface Acceptable {
    public final String HOME_ID = "^HS\\d{4}$";
    public final String BOOKING_ID = "^B\\d{5}$";
    public final String PHONE = "^0\\d{9}$";
    public final String INTEGER = "^\\d+$";
    public final String TOUR_ID = "^T\\d{5}$";
    public final String NAME = "[A-Z a-z]{2,25}";
    public static boolean isValid(String a, String regex){
        return a.matches(regex);
    }
}