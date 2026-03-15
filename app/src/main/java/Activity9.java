/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity9 {
    public static void main(String []args){
     Scanner scan = new Scanner(System.in);
        String password;
        
        System.out.println("Enter password");
        password = scan.nextLine();
        
    if (password.equals("admin123")){
        System.out.println( "Access granted");
    }
    else{
        System.out.println( "Access Denied");
    }
 }
}