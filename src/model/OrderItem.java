package model;

public class OrderItem {
    private MenuItem item;
    private int qty;

    public OrderItem(MenuItem item, int qty) {
        this.item = item;
        this.qty = qty;
    }

    public MenuItem getItem() { return item; }
    public int getQty() { return qty; }
    public void addQty() { qty++; }
    public void addQty(int val) {
        qty += val;
    }

}
