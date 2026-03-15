/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import java.util.*;
public class Activity10 {
    public static void main(String []args){
     Scanner scan = new Scanner(System.in);
     int age;
        
        System.out.println("Enter age");
        age =scan.nextInt();
     
    if (age < 13){
        System.out.println( "Child" );
    }
    else if( age >= 13 && age <=19 ){
        System.out.println( "Teen" );
    }
    else if ( age >= 20 && age <=59){
        System.out.println( "Adult" );
    }
    else if ( age >=60){
        System.out.println( "Senior" );
    }
    else {
        System.out.println( "Invalid" );
    }
}
}