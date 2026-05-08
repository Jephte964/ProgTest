/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.isales;

// PrintSales.java
public class PrintSales extends Sales {

    // Constructor
    public PrintSales(SalesModel model) {
        super(model);
    }

    // Print method
    public void print() {
        System.out.println("Shoe Brand : " + getShoeBrand());
        System.out.println("Shoe Brand Sales : " + getBrandSales());
    }
}
