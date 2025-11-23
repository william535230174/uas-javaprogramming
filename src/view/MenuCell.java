package view;

import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

import model.MenuItem;
import controller.MainController;

public class MenuCell extends ListCell<MenuItem> {

    private MainController controller;

    public MenuCell(MainController controller) {
        this.controller = controller;
    }

    @Override
    protected void updateItem(MenuItem item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setGraphic(null);
        } else {
            Text nama = new Text(item.getNama() + "  Rp " + item.getHarga());
            Button tambah = new Button("+");

            tambah.setOnAction(e -> controller.addToCart(item));

            HBox box = new HBox(15, nama, tambah);
            box.getStyleClass().add("cell-box");

            setGraphic(box);
        }
    }
}
