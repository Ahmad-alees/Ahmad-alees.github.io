/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.myproject.program;

import java.util.Scanner;

/**
 *
 * @author Ahmad
 */
public class Program {

    public static void main(String[] args) {
    
        // Q1 Finding the Average
        Scanner x = new Scanner(System.in);
        System.out.println("write the first number");
        int first = x.nextInt();
        System.out.println("write the second number");
        int second = x.nextInt();
        System.out.println("write the third number");
        int third = x.nextInt();
        System.out.println("write the fourth number");
        int fourth = x.nextInt();
        int sum = first+second+third+fourth;
        float avrg = sum/4F;
        System.out.println("The Average is: "+avrg +"%");

        
        
         //Q2 Shekel to Dollar
        Scanner y = new Scanner(System.in); 
        System.out.println("Enter the amount in Shekel");
        int shekels = y.nextInt();
        float dollars = shekels/3.21F;
        System.out.println("The amount in Dollar is : $" + dollars );

       
            
        
        
        
        //Q3 Welcome sentence
        Scanner z = new Scanner(System.in);
        System.out.println("Please Enter Your Name") ;
        String name = z.nextLine();
        System.out.println("Welcome "+"\""+name+ "\"" +" to UCAS.") ;
        System.out.println("Goodbye "+" \"" + name + "\".") ;

              
        
        
        //Q4   Date Of Bitrh
        Scanner s = new Scanner(System.in);
        System.out.println("Please Enter Your Date of Birth");
        int age = s.nextInt();
        int ay = 2026 - age ; 
        System.out.println("The Age is: "+ay);

    }
    }
 
