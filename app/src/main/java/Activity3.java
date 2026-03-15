/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity3 {
    public static void main(String []args){
        Scanner scan = new Scanner(System.in);
        double num1;
        double num2;
        double num3;
        
        System.out.println("Enter number");
        num1=scan.nextDouble();
        
        System.out.println("Enter number");
        num2=scan.nextDouble();
        
        System.out.println("Enter number");
        num3=scan.nextDouble();
        
    if (num1 >= num2 && num1 >= num3 ){
        System.out.println(num1 + " is the largest number");
    }
    else if (num2 >= num1 && num2 >= num3){
       System.out.println(num2 + " is the largest");
    }
    else {
        System.out.println(num3 + " is the largest");
    }
}
}