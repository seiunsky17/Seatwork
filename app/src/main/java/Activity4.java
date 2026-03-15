

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity4 {
    public static void main(String []args){
        Scanner scan = new Scanner(System.in);
        int year;
        
        System.out.println("Enter year:");
        year=scan.nextInt();
    
     
        if (year % 400 == 0) {
            System.out.println(year + " is a leap year.");
        } 
        else if (year % 4 == 0 && year % 100 != 0) {
            System.out.println(year + " is a leap year.");
        }
        else {
            System.out.println(year + " is not a leap year");
        }
    }
}