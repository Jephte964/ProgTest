/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.isales;

// RunApplication.java
public class RunApplication {

    public static void main(String[] args) {

        // Create and populate model
        SalesModel model = new SalesModel();
        model.ShoeBrand = "Nike";
        model.BrandSales = 100;

        // Create PrintSales object
        PrintSales sales = new PrintSales(model);

        // Execute print method
        sales.print();
    }
}