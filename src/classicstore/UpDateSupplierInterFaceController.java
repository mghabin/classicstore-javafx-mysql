/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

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
public class UpDateSupplierInterFaceController implements Initializable {

    @FXML
    private Label firstnameLB;

    @FXML
    private TextField phoneTX;

    @FXML
    private Label lastnameLB;

    @FXML
    private Label phoneLB;

    @FXML
    private TextField lastnameTX;

    @FXML
    private Button backBT;

    @FXML
    private Button confermeBT;

    @FXML
    private Label titleLB;

    @FXML
    private TextField firstnameTX;

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("SupplierInterFace.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Supplier page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void confermeBTact(ActionEvent event) throws SQLException {
        Connection con = DBConnector.getConnection();

        if (!firstnameTX.getText().equals("")) {
            con.prepareStatement("update supplier set firstname='" + firstnameTX.getText() + "' where sid=" + SupplierInterFaceController.ss.getSupid()).executeUpdate();
            firstnameTX.setText("");
        }
        if (!phoneTX.getText().equals("")) {
            con.prepareStatement("update supplier set phone=" + phoneTX.getText() + " where sid=" + SupplierInterFaceController.ss.getSupid()).executeUpdate();
            phoneTX.setText("");
        }
        if (!lastnameTX.getText().equals("")) {
            con.prepareStatement("update supplier set lastname='" + lastnameTX.getText() + "' where sid=" + SupplierInterFaceController.ss.getSupid()).executeUpdate();
            lastnameTX.setText("");
        }
        Alert a= new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("DONE");
        a.setContentText("the supplier "+SupplierInterFaceController.ss.getSupid()+" has been Updated");
        a.show();
        
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        firstnameLB.setText(SupplierInterFaceController.ss.getFirstname());
        lastnameLB.setText(SupplierInterFaceController.ss.getLastname());
        phoneLB.setText(String.valueOf(SupplierInterFaceController.ss.getPhone()));
        titleLB.setText("the Supplier ID " + SupplierInterFaceController.ss.getSupid());
    }

}
