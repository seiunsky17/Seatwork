/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity5 {
    public static void main(String []args){
        Scanner scan = new Scanner(System.in);
        double grade;
        
        System.out.println("Enter grade");
        grade=scan.nextDouble();
    
    if (grade >= 75.0){
        System.out.println( "passed");
    }
    else {
        System.out.println( "failed");
    }
}
}