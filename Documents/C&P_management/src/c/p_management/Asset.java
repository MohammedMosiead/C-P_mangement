/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package c.p_management;


 public abstract class Asset {
    private String id;
    private String name;
    private double value;
    private String department;

    public Asset(String id, String name, double value, String department) {
        this.id = id;
        this.name = name;
        this.value = value;
        this.department = department;
    }

    // Encapsulation
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return value;
    }

    public String getDepartment() {
        return department;
    }

    public void updateValue(double newValue) {
        this.value = newValue;
    }

    public void transferTo(String newDept) {
        this.department = newDept;
    }

    // Polymorphism
    public abstract void displayInfo();
}

    

