/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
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
public class InsertSupplierController implements Initializable {

    @FXML
    private Button insertBT;

    @FXML
    private TextField phoneTX;

    @FXML
    private TextField lastnameTX;

    @FXML
    private Button backBT;

    @FXML
    private TextField firstnameTX;

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("SupplierInterFace.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("supplier page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void insertBTact(ActionEvent event) {
        if (!firstnameTX.getText().equals("") || !lastnameTX.equals("") || !phoneTX.equals("")) {
            String g = "1";
            try {
                Connection con = DBConnector.getConnection();
                Statement s = con.createStatement();
                ResultSet rs = s.executeQuery("select max(sid) as mx from supplier");

                while (rs.next()) {
                    g = rs.getString("mx");
                }
                if (g == null) {
                    g = "1";
                } else {
                    g = String.valueOf(Integer.valueOf(g) + 1);
                }
                con.prepareStatement("insert into supplier values (" + Integer.valueOf(g) + ",'" + firstnameTX.getText() + "','" + lastnameTX.getText() + "'," + Integer.valueOf(phoneTX.getText()) + ",1)").executeUpdate();
                con.close();
                Alert a = new Alert(Alert.AlertType.CONFIRMATION);
                a.setTitle("done");
                a.setContentText("supplier " + firstnameTX.getText() + " has been added");
                a.show();
                phoneTX.setText("");
                firstnameTX.setText("");
                lastnameTX.setText("");
            } catch (Exception e) {
                System.out.println(e);
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setTitle("erorr");
                a.setContentText("some thing erorr");
                a.show();

            }
        } else {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("Erorr");
            a.setContentText("make sure that all fileds are full");
            a.show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

}
