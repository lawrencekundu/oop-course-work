/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.questionone;

import java.util.Scanner;

/**
 *
 * @author ezra
 */
public class QuestionOne {

    public static void main(String[] args) {
        //take user input
        try (Scanner input = new Scanner(System.in)) {
            //take user input
            System.out.print("Enter initial velocity (m/s): ");
            double velocity = input.nextDouble();//reads the next token of input as a double.
            
            System.out.print("Enter launch angle (degrees): ");
            double angleDegrees = input.nextDouble();
            
            //convert angle to radius
            
            double angleRadians = Math.toRadians(angleDegrees);
            
            // Constants
            //the purpose of final variable is to create a constant, meaning its value cannot be changed
            final double g = 9.8; // acceleration due to gravity (m/s^2)
            
            // Physics calculations
            
            /*
              Time of flight: T= 2usinθ/g
              Maximum height: H = (u^2sin^2 θ)/2g
              Horizontal range: R = u^2sin2θ/g
               where 
               u = initial velocity (m/s)
               θ = launch angle (degrees, converted to radians)
            */
            double timeOfFlight = (2 * velocity * Math.sin(angleRadians)) / g;
            double maxHeight = (Math.pow(velocity * Math.sin(angleRadians), 2)) / (2 * g);
            double range = (Math.pow(velocity, 2) * Math.sin(2 * angleRadians)) / g;
            
            //  Display results
            
            /* %.2f is a format specifiers.
            % signifies the  begining of a format.
            .2 indicates that he floating-point number should be displayed 
            with exactly two digits after the decimal point.
            f: This is the conversion character for floating-point numbers,
            */
            System.out.println("\n--- Projectile Motion Results ---");
            System.out.printf("Time of Flight: %.2f seconds%n", timeOfFlight);
            System.out.printf("Maximum Height: %.2f meters%n", maxHeight);
            System.out.printf("Horizontal Range: %.2f meters%n", range);
        }


    }
}
