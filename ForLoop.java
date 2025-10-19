/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.forloop;

import java.util.Scanner;

public class ForLoop {
        
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of SACCOmembers: ");
        int members = scanner.nextInt();

        for (int i = 1; i <= members; i++) {
            System.out.println("\n--- Member " + i + " ---");

            System.out.print("Enter principal amount: ");
            double principal = scanner.nextDouble();

            System.out.print("Enter time period (years): ");
            int time = scanner.nextInt();

            double rate = 0.05;
            double interest = principal * rate * time;
            double amount = principal + interest;

            System.out.println("Investment Value after " + time + " years: " + amount);
        }

        scanner.close();
    }
}



