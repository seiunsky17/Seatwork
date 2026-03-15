/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity8 {
    public static void main(String []args){
        Scanner scan = new Scanner(System.in);
        String text1,text2;
        
        
        System.out.println("Enter text no. 1");
        text1=scan.nextLine();
        
        System.out.println("Enter text no. 2");
        text2=scan.nextLine();
    
    if (text1.equalsIgnoreCase(text2)){
        System.out.println( "They are the same");
    }
    else {
        System.out.println( "They are not the same");
    }
        
}
}