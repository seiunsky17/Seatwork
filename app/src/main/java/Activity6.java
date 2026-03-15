/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char nl;
       
        System.out.println(" Enter a single character");
        nl = scan.next().charAt(0);
    
    if ( Character.isLetter(nl)){
        System.out.println( nl + " is an Alphabet");
    }
    else if ( Character.isDigit(nl)){
        System.out.println( nl + " is a Digit");
    }
    else {
        System.out.println("Other Characters");
    }

}
}