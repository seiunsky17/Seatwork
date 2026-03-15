/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char letter;
       
        System.out.println(" Enter a letter");
        letter = scan.next().charAt(0);
    
    if (Character.isUpperCase(letter)){
        System.out.println( letter + " is an Uppercase");     
    }
    else if (Character.isLowerCase(letter)){
        System.out.println( letter + " is a Lowercase");
    }
    else {
        System.out.println( "Invalid input");
    }
}
}