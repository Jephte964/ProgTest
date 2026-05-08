/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.isales;

// Sales.java
public abstract class Sales implements ISales {

    protected String shoeBrand;
    protected int brandSales;

    // Constructor
    public Sales(SalesModel model) {
        this.shoeBrand = model.ShoeBrand;
        this.brandSales = model.BrandSales;
    }

    // Return shoe brand
    @Override
    public String getShoeBrand() {
        return shoeBrand;
    }

    // Return sales amount
    @Override
    public int getBrandSales() {
        return brandSales;
    }
}
