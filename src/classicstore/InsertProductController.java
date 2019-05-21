/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 */
public class InsertProductController implements Initializable {

    @FXML
    private Button insertBT;

    @FXML
    private TextField barcodeTX;

    @FXML
    private TextField priceTX;

    @FXML
    private TextField quantTX;

    @FXML
    private TextField sizeTX;

    @FXML
    private Button backBT;

    @FXML
    private TextField brandTX;
    @FXML
    private TextField productTypeTX;

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("ProductFXML.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Product Page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void insertBTact(ActionEvent event) {
        if (!barcodeTX.getText().equals("") && !brandTX.getText().equals("") && !priceTX.getText().equals("") && !sizeTX.getText().equals("") && !quantTX.getText().equals("")) {
            Product p = new Product(sizeTX.getText(), brandTX.getText(),productTypeTX.getText(), Integer.valueOf(priceTX.getText()), Integer.valueOf(barcodeTX.getText()), Integer.valueOf(quantTX.getText()));
            try {
                Connection con = DBConnector.getConnection();
                con.prepareStatement("insert into product values (" + Integer.valueOf(barcodeTX.getText()) + ",'" + sizeTX.getText() + "','" + brandTX.getText() + "'," + Integer.valueOf(priceTX.getText()) + "," + Integer.valueOf(quantTX.getText()) +",'"+productTypeTX.getText() +"',1)").executeUpdate();
                con.close();
                Alert a = new Alert(Alert.AlertType.CONFIRMATION);
                a.setTitle("Done");
                a.setContentText("the product parcode " + barcodeTX.getText() + " has been added");
                a.show();
                brandTX.setText("");
                sizeTX.setText("");
                barcodeTX.setText("");
                priceTX.setText("");
                quantTX.setText("");
                productTypeTX.setText("");
            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.WARNING);
                a.setTitle("Something wronge");
                a.setContentText("make sure that this product is allready in the table or make sure that fields of number is currect");
                a.show();
            }

        } else {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("fill all the fields");
            a.setContentText("You Have To Fill All The Fields");
            a.show();
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

}
