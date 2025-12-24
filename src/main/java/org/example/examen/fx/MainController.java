package org.example.examen.fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;

import java.io.IOException;

public class MainController {

    @FXML
    private AnchorPane contentPane;

    @FXML
    private MenuItem menuBooks, menuLoans, menuExit;

    @FXML
    void handleMenu(ActionEvent event) {
        try {
            if(event.getSource() == menuBooks) {
                loadUI("BooksView.fxml");
            } else if(event.getSource() == menuLoans) {
                loadUI("LoanView.fxml");
            } else if(event.getSource() == menuExit) {
                System.exit(0);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadUI(String fxml) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fxml));
        contentPane.getChildren().clear();
        contentPane.getChildren().add(root);

        // stretch
        AnchorPane.setTopAnchor(root, 0.0);
        AnchorPane.setBottomAnchor(root, 0.0);
        AnchorPane.setLeftAnchor(root, 0.0);
        AnchorPane.setRightAnchor(root, 0.0);
    }
}
