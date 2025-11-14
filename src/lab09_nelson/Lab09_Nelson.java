/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab09_nelson;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 *
 * @author 6317924
 */
public class Lab09_Nelson extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(Lab09_Nelson.class, args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("MainView.fxml"));
        
//        newItem.setAccelerator(KeyCombination.KeyCombanation("Ctrl + N"));
        
        Scene scene = new Scene(root, 500, 700);
        stage.setScene(scene);
        stage.show();
    }
    
}
