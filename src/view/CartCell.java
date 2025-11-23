package view;

import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

import model.OrderItem;

public class CartCell extends ListCell<OrderItem> {

    @Override
    protected void updateItem(OrderItem orderItem, boolean empty) {
        super.updateItem(orderItem, empty);

        if (empty || orderItem == null) {
            setGraphic(null);
        } else {
            Text nama = new Text(orderItem.getItem().getNama());
            Text qty = new Text(String.valueOf(orderItem.getQty()));
            Text price = new Text("Rp " + orderItem.getItem().getHarga() * orderItem.getQty());

            Button minus = new Button("-");
            Button plus = new Button("+");

            minus.setOnAction(e -> {
                if (orderItem.getQty() > 1) {
                    orderItem.addQty(-1);
                } else {
                    getListView().getItems().remove(orderItem);
                }
                getListView().refresh();
            });

            plus.setOnAction(e -> {
                orderItem.addQty(1);
                getListView().refresh();
            });

            HBox box = new HBox(15, nama, minus, qty, plus, price);
            box.getStyleClass().add("cell-box");

            setGraphic(box);
        }
    }
}

