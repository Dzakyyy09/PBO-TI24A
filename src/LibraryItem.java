/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ICT_B_00
 */
public abstract class LibraryItem {
    protected String title;
    protected int year;
    
    public LibraryItem(String title, int year){
        this.title = title;
        this.year = year;
    }      
        public abstract void showInfo();
    
}
