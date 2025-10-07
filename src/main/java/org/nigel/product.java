package org.nigel;

public class product {
    public String getItem() {
        return Item;
    }

    public void setItem(String item) {
        Item = item;
    }

    public double getItemPrice() {
        return ItemPrice;
    }

    public void setItemPrice(double itemPrice) {
        ItemPrice = itemPrice;
    }

    public int getItemId() {
        return ItemId;
    }

    public void setItemId(int itemId) {
        ItemId = itemId;
    }

    private String Item;
    private double ItemPrice;
    private int ItemId;
    public product() {}
    public product(String[] inputSplit) {}
    public product(String Item, double ItemPrice, int ItemId) {
        this.Item = Item;
        this.ItemPrice = ItemPrice;
        this.ItemId = ItemId;
    }

    public String ToCsvFormat() {
        return this.ItemId + "|" + this.Item + "|" + this.ItemPrice;
    }
}
