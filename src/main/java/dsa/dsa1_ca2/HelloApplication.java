package dsa.dsa1_ca2;

import dsa.dsa1_ca2.models.AuctionLot;
import dsa.dsa1_ca2.models.Bidder;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import dsa.dsa1_ca2.controllers.Controller;

public class HelloApplication extends Application {
    private static Stage stage;
    private static FXMLLoader fxmlLoader;
    @Override
    public void start(Stage stage) throws IOException {
        fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("lots-list-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 600);
        Controller controller = fxmlLoader.getController();
        controller.initView();
        stage.setTitle("Auction Lot Manager");
        stage.setScene(scene);
        stage.show();
        this.stage = stage;
    }

    public static void switchView(String path){
        //System.out.println(path);
        fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(path));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 1000, 600);
            Controller controller = fxmlLoader.getController();
            controller.initView();
            stage.setTitle("Auction Lot Manager");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void switchView(String path, AuctionLot lot){
        fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(path));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 1000, 600);
            Controller controller = fxmlLoader.getController();
            controller.initView(lot);
            stage.setTitle("Auction Lot Manager");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void switchView(String path, Bidder bidder){
        fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(path));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 1000, 600);
            Controller controller = fxmlLoader.getController();
            controller.initView(bidder);
            stage.setTitle("Auction Lot Manager");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
