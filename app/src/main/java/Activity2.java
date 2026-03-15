/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity2 {
    public static void main(String []args){
        Scanner scan = new Scanner(System.in);
        int num;
        
        System.out.println("Enter number");
        num=scan.nextInt();
        
        if(num % 2==0){
            System.out.println(num + " is even");
    }
        else{
            System.out.println(num + " is odd");
        }
}
}

