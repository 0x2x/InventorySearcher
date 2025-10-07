package org.nigel;

import java.util.ArrayList;

public class inventory{
    public ArrayList<product> getInventoryList() {
        return inventoryList;
    }

    public void setInventoryList(ArrayList<product> inventoryList) {
        this.inventoryList = inventoryList;
    }

    private ArrayList<product> inventoryList;


    public ArrayList<product> getInventory() {
        return this.inventoryList;
    }
}
