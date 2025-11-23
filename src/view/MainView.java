package view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.collections.ListChangeListener;

import controller.MainController;
import model.MenuItem;
import model.OrderItem;

public class MainView {

    public void start(Stage stage) {
        MainController controller = new MainController();

        ListView<MenuItem> menuList = new ListView<>(controller.menu);
        menuList.setCellFactory(lv -> new MenuCell(controller));

        ListView<OrderItem> cartList = new ListView<>(controller.cart);
        cartList.setCellFactory(lv -> new CartCell());

        Label total = new Label("Total: Rp 0");

        Button confirm = new Button("Konfirmasi");
        confirm.setOnAction(e -> {
            System.out.println("Pesanan diproses. Total Rp " + controller.getTotal());
        });

        controller.cart.addListener(
            (ListChangeListener<OrderItem>) change -> 
                total.setText("Total: Rp " + controller.getTotal())
        );

        HBox bottom = new HBox(25, total, confirm);
        bottom.setPadding(new Insets(15));
        bottom.getStyleClass().add("total-bar");

        BorderPane root = new BorderPane();
        root.setLeft(menuList);
        root.setCenter(cartList);
        root.setBottom(bottom);

        Scene scene = new Scene(root, 800, 500);
        scene.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Pemesanan Makanan");
        stage.show();
    }
}
