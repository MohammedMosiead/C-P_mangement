/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package c.p_management;

/**
 *
 * @author DELL
 */

 public class ElectronicAsset extends Asset {

    private String brand;
    private int warrantyYears;

    public ElectronicAsset(String id, String name, double value, String department,
                           String brand, int warrantyYears) {

        super(id, name, value, department);  // inheritance
        this.brand = brand;
        this.warrantyYears = warrantyYears;
    }

    public String getBrand() {
        return brand;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    @Override
    public void displayInfo() {
        System.out.println("\n[عهدة الكترونية]");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Value: " + getValue());
        System.out.println("Department: " + getDepartment());
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warrantyYears + " years");
    }
}

    

