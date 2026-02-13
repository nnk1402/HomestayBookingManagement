/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Inputter {
    public static Scanner sc = new Scanner(System.in);
    //Hàm này có 3 kiểu trả về, ở kiểu trả về thứ 2 tức là trả về null sẽ làm cho chương trình thoát ra khỏi menu còn trả về chuỗi rỗng giúp người dùng skip cập nhật thông tin bằng cách nhấn enter
    public static String inputAndCheck(String mess, String regex, String error, boolean Update){
        for (int i = 0; i < 3; i++){
            System.out.print(mess); String input = sc.nextLine().trim();
            if (Update && input.isEmpty()) return input;
            if (regex == null && !input.isEmpty()) return input; //Với những chuỗi không cần kiểm tra thì ta có thể set parameter của regex về null để tiến hành nhập dữ liệu
            if (regex != null && Acceptable.isValid(input, regex)) return input;
            System.out.println(error);
        }
        return null;
    }
    
    public static String option(){
        String option = sc.nextLine();
        return option;
    }
}