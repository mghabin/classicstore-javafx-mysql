/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 */
public class HOMEController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @FXML
    public Label WELLCOMElab;
    
    @FXML
    private Button customersBTN;
    
    @FXML
    private Button ordersBTN;
    
    @FXML
    private Button ShowSellingOrdersBTN;

    @FXML
    private Button hi2;

    @FXML
    private Button hi;

    @FXML
    private Button EMPLOYEEINTERFACE;
    
    @FXML
    private Button showreportBTN;

    @FXML
    private Button logoutbt;

    @FXML
    void logoutbtonact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("LogIn.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("LogIn page");
        stage.show();
        EMPLOYEEINTERFACE.getScene().getWindow().hide();
    }

    @FXML
    void EMPLOYEEINTERFACEact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("FXMLDocument.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("HR Page");
        stage.show();
        EMPLOYEEINTERFACE.getScene().getWindow().hide();
    }
    
    @FXML
    void customersOnAct(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("Customer.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("CUSTOMERS PAGE");
        stage.show();
        customersBTN.getScene().getWindow().hide();
    }
    
    @FXML
    void ordersOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("orders.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("ORDERS PAGE");
        stage.show();
        ordersBTN.getScene().getWindow().hide();
    }

    @FXML
    void supplierAct(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("SupplierInterFace.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Supplier InterFace Page");
        stage.show();
        EMPLOYEEINTERFACE.getScene().getWindow().hide();
    }

    @FXML
    void product(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("ProductFXML.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Product Page");
        stage.show();
        EMPLOYEEINTERFACE.getScene().getWindow().hide();
    }

    @FXML
    void Productsact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("AllProducts.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("AllProducts Page");
        stage.show();
        EMPLOYEEINTERFACE.getScene().getWindow().hide();
    }
    
    @FXML
    void ShowSellingOrders(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("ShowOrders.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("ALL SELLING ORDERS");
        stage.show();
        ShowSellingOrdersBTN.getScene().getWindow().hide();
    }

    @FXML
    void ShowOrdersBoughtact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("OrdersBought.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("OrdersBought Page");
        stage.show();
        EMPLOYEEINTERFACE.getScene().getWindow().hide();
    }
    
    @FXML
    void showreportOnAction(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("Report.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("REPORT Page");
        stage.show();
        showreportBTN.getScene().getWindow().hide();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        WELLCOMElab.setText("wellcome back " + LogInController.firstnamee);
    }

}
