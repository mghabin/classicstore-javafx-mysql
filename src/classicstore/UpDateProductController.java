/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import static classicstore.FXMLDocumentController.statem;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 */
public class UpDateProductController implements Initializable {


    @FXML
    private Label priceLB;

    @FXML
    private Label brandLB;


    @FXML
    private Label sizeLB;

    @FXML
    private Button updateBT;


    @FXML
    private TextField priceTX;


    @FXML
    private TextField sizeTX;

    @FXML
    private Button backBT;

    @FXML
    private Label titleLB;

    @FXML
    private TextField brandTX;
    
    @FXML
    private Label productTypeLB;
    
    @FXML
    private TextField productTypeTX;

    @FXML
    void updateBTact(ActionEvent event) throws SQLException {
        Connection con = DBConnector.getConnection();

        if (!brandTX.getText().equals("")) {
            con.prepareStatement("update product set brand='" + brandTX.getText() + "' where barcode=" + ProductFXMLController.p.getBarcode()).executeUpdate();
            brandTX.setText("");
        }
        if (!sizeTX.getText().equals("")) {
            con.prepareStatement("update product set size='" + sizeTX.getText() + "' where barcode=" + ProductFXMLController.p.getBarcode()).executeUpdate();
            sizeTX.setText("");
        }
        if (!priceTX.getText().equals("")) {
            con.prepareStatement("update product set price='" + priceTX.getText() + "' where barcode=" + ProductFXMLController.p.getBarcode()).executeUpdate();
            priceTX.setText("");
        }
        if (!productTypeTX.getText().equals("")) {
            con.prepareStatement("update product set producttype='" + productTypeTX.getText() + "' where barcode=" + ProductFXMLController.p.getBarcode()).executeUpdate();
            productTypeTX.setText("");
        }
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("DONE");
        a.setContentText("the product " + ProductFXMLController.p.getBarcode() + " has been Updated");
        a.show();

    }

    @FXML
    void backBTact(ActionEvent event) throws IOException {

        Parent p = FXMLLoader.load(getClass().getResource("ProductFXML.fxml"));
        Scene s1 = new Scene(p);
        Stage s2 = new Stage();
        s2.setScene(s1);
        s2.show();
        s2.setTitle("Products");
        backBT.getScene().getWindow().hide();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        titleLB.setText("UpDate " + String.valueOf(ProductFXMLController.p.getBarcode()));
        priceLB.setText("Price: " + String.valueOf(ProductFXMLController.p.getPrice()));
        brandLB.setText("Barnd: " + ProductFXMLController.p.getBrand());
        sizeLB.setText("Size: " + ProductFXMLController.p.getSize());
        productTypeLB.setText("productType: "+ProductFXMLController.p.getProductType() );

    }
}
