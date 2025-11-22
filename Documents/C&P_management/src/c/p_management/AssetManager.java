/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package c.p_management;

import java.util.ArrayList;

 public class AssetManager {

    private ArrayList<Asset> assets = new ArrayList<>();

    public void addAsset(Asset asset) {
        assets.add(asset);
        System.out.println("لقد اضيفت عهدة بنجاح");
    }

    public void viewAssets() {
        if (assets.isEmpty()) {
            System.out.println("لاتوجد اي عهدة.");
            return;
        }

        for (Asset a : assets) {
            a.displayInfo();  // polymorphism
        }
    }

    public Asset searchById(String id) {
        for (Asset a : assets) {
            if (a.getId().equalsIgnoreCase(id)) {
                return a;
            }
        }
        return null;
    }

    public boolean deleteAsset(String id) {
        Asset found = searchById(id);
        if (found != null) {
            assets.remove(found);
            return true;
        }
        return false;
    }

    public int getTotalAssets() {
        return assets.size();
    }
}

    

