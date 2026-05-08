/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shosalescalculator;

public class ShoSalesCalculator {

    public static void main(String[] args) {

        int[] nike = {100, 88, 75, 65};
        int[] adidas = {150, 92, 45, 95};
        int[] reebok = {70, 103, 90, 175};

        displayBrandReport("Nike", nike);
        displayBrandReport("Adidas", adidas);
        displayBrandReport("Reebok", reebok);
    }
    public static void displayBrandReport(String brand, int[] sales) {

        int total = 0;
        int min = sales[0];
        int max = sales[0];

        System.out.println("===================================");
        System.out.println("Brand: " + brand);
        System.out.println("Quarterly Sales:");
        
        for (int i = 0; i < sales.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + sales[i]);

            total += sales[i];

            if (sales[i] < min) {
                min = sales[i];
            }

            if (sales[i] > max) {
                max = sales[i];
            }
        }

        double average = (double) total / sales.length;

        System.out.println("-----------------------------------");
        System.out.println("Total Sales   : " + total);
        System.out.println("Average Sales : " + average);
        System.out.println("Minimum Sales : " + min);
        System.out.println("Maximum Sales : " + max);
        System.out.println("===================================\n");
    }
}
