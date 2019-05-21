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

public class AddCustomerController implements Initializable{

    @FXML
    private Button addBTN;

    @FXML
    private TextField firstnameTxt;

    @FXML
    private TextField lastnameTxt;

    @FXML
    private TextField addressTxt;

    @FXML
    private TextField rankTxt;

    @FXML
    private Button backBTN;

    @FXML
    void addOnAct(ActionEvent event) {
    	if (!firstnameTxt.getText().equals("") && !lastnameTxt.getText().equals("") && !addressTxt.getText().equals("") && !rankTxt.getText().equals("")) {
    		try {
    		Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            
            ResultSet rs = st.executeQuery("select max(cid) as mx from customer");
            String o = null;
            int cid = 1;
            while (rs.next()) {
            	o = rs.getString("mx");
            }
            if (o != null) {
            	cid = Integer.valueOf(o);
            	cid += 1;
            }  
    		Customer c = new Customer(cid, firstnameTxt.getText(), lastnameTxt.getText(), addressTxt.getText(), rankTxt.getText());   
            
    		con.prepareStatement("insert into customer values (" + cid + ", '" + firstnameTxt.getText() + "', '" + lastnameTxt.getText() + "', '" + addressTxt.getText() + "', '" + rankTxt.getText() +"',1);").executeUpdate();
            con.close();
            Alert a = new Alert(Alert.AlertType.CONFIRMATION);
            a.setTitle("Done");
            a.setContentText("the customer has been added");
            a.show();
            firstnameTxt.setText("");
            lastnameTxt.setText("");
            addressTxt.setText("");
            rankTxt.setText("");

            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.WARNING);
                a.setTitle("Something wronge");
                a.setContentText("make sure that the customer data is currect!!!");
                a.show();
            }

        } else {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("fill all the fields");
            a.setContentText("You Have To Fill All The Fields");
            a.show();
        }
    }

    @FXML
    void backOnAct(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("Customer.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("ADD CUSTOMER PAGE");
        stage.show();
        addBTN.getScene().getWindow().hide();
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}

}
