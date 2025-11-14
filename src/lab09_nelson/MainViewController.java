/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package lab09_nelson;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author 6317924
 */
public class MainViewController implements Initializable {

    @FXML
    private MenuItem newItem;
    @FXML
    private MenuItem openItem;
    @FXML
    private MenuItem closeItem;
    @FXML
    private MenuItem saveItem;
    @FXML
    private CheckMenuItem gridItems;
    @FXML
    private MenuItem copyItem;
    @FXML
    private Menu searchMenu;
    @FXML
    private MenuItem findItem;
    @FXML
    private MenuItem replaceItem;
    @FXML
    private RadioMenuItem smallItem;
    @FXML
    private RadioMenuItem mediumItem;
    @FXML
    private RadioMenuItem largeItems;
    @FXML
    private Pane mainPane;

    public void initialize(URL location, ResourceBundle resources) {
        ToggleGroup tg = new ToggleGroup();
        smallItem.setToggleGroup(tg);
        mediumItem.setToggleGroup(tg);
        largeItems.setToggleGroup(tg);
        closeItem.setDisable(true); // disabled until a file is "opened"
        
       ContextMenu popup = new ContextMenu();
       MenuItem help = new MenuItem("Help");
       MenuItem inspect = new MenuItem("Inspect");
       popup.getItems().addAll(help, inspect);
       
       mainPane.setOnMouseClicked(e -> {
           if (e.getButton() == MouseButton.SECONDARY) {
               popup.show(mainPane, e.getScreenX() - 50, e.getScreenY() - 25);
           }
       });
}   

    @FXML
    private void handleNew() {
        System.out.println("NEW has been pressed");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
    }


    @FXML
    private void handleOpen(ActionEvent event) {
        System.out.println("Open has been pressed");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
    }

    @FXML
    private void handleClose(ActionEvent event) {
        System.out.println("Close has been pressed");
        newItem.setDisable(false);
        openItem.setDisable(false);
        closeItem.setDisable(true);
    }

    @FXML
    private void handleSave(ActionEvent event) {
    }

    @FXML
    private void handleGrid() {
        if (gridItems.isSelected()) {
            System.out.println("USE GRIDLINES selected");    
        } else {
            System.out.println("USE GRIDLINES unselected");
        }
}


    @FXML
    private void handleCopy(ActionEvent event) {
    }

    @FXML
    private void handleFind(ActionEvent event) {
    }

    @FXML
    private void handleReplace(ActionEvent event) {
    }

    @FXML
    private void handleSizeSmall(ActionEvent event) {
        System.out.println("Small selected");
    }

    @FXML
    private void handleSizeMedium(ActionEvent event) {
        System.out.println("Medium selected");
    }

    @FXML
    private void handleSizeLarge(ActionEvent event) {
        System.out.println("Medium selected");
    }
    
}
