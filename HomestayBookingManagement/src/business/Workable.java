/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package business;

/**
 *
 * @author ADMIN
 * @param <T>
 */
public interface Workable<T>{
    public void addNew();
    public void update();
    public void showAll();
    public int searchById(String s);
    public void readFromFile();
    public void saveToFile();
    public T dataToObject(String s);
}