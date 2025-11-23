package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.MenuItem;
import model.OrderItem;

public class MainController {
    public ObservableList<MenuItem> menu = FXCollections.observableArrayList();
    public ObservableList<OrderItem> cart = FXCollections.observableArrayList();

    public MainController() {
        menu.add(new MenuItem("Ayam Goreng", 22000));
        menu.add(new MenuItem("Sate Ayam", 18000));
        menu.add(new MenuItem("Es Teh", 6000));
    }

    public void addToCart(MenuItem item) {
        for (OrderItem oi : cart) {
            if (oi.getItem().getNama().equals(item.getNama())) {
                oi.addQty();
                return;
            }
        }
        cart.add(new OrderItem(item, 1));
    }

    public int getTotal() {
        int total = 0;
        for (OrderItem oi : cart) {
            total += oi.getItem().getHarga() * oi.getQty();
        }
        return total;
    }
}
