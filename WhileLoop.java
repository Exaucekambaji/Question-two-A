/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.forloop;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class WhileLoop {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of SACCO members: ");
        int members = scanner.nextInt();

        int i = 1;
        while (i <= members) {
            System.out.println("\n--- Member " + i + " ---");

            System.out.print("Enter principal amount: ");
            double principal = scanner.nextDouble();

            System.out.print("Enter time period (years): ");
            int time = scanner.nextInt();

            double rate = 0.05;
            double interest = principal * rate * time;
            double amount = principal + interest;

            System.out.println("Investment Value after " + time + " years: UGX " + amount);
            i++;
        }

        scanner.close();
    }
}

    
