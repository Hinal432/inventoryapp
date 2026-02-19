/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventoryyapp;

/**
 *
 * @author praxi Hinal
 */
public class Inventoryyapp {

    

    public class InventoryTracker {

    public static void main(String[] args) {
        System.out.println("Inventory Tracker Started");
    }

    public static void checkStockLevel(int stock) {
        System.out.println("Current stock level: " + stock);
    }
    
    public static void alertLowStock(int stock) {
    if(stock < 10) {
        System.out.println("Warning: Low Stock!");
    } else {
        System.out.println("Stock level is sufficient.");
    }
}
}
}
