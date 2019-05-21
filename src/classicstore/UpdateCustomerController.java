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

public class UpdateCustomerController implements Initializable{


    @FXML
    private Label firstnameLabel;

    @FXML
    private Label lastnameLabel;

    @FXML
    private Label addressLabel;

    @FXML
    private Label rankLabel;

    @FXML
    private Button updateBTN;

    @FXML
    private Button backBTN;

    @FXML
    private TextField firstnameTxt;

    @FXML
    private TextField lastnameTxt;

    @FXML
    private TextField addressTxt;

    @FXML
    private TextField rankTxt;

    @FXML
    void backOnAct(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("Customer.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("ADD CUSTOMER PAGE");
        stage.show();
        backBTN.getScene().getWindow().hide();
    }

    @FXML
    void updateOnAct(ActionEvent event) throws SQLException {
    	try {
    		if(!firstnameTxt.getText().equals("") || !lastnameTxt.getText().equals("") || !addressTxt.getText().equals("") || !rankTxt.getText().equals("")){
    			Connection con = DBConnector.getConnection();

                if (!firstnameTxt.getText().equals("")) {
                    con.prepareStatement("update customer set firstname='" + firstnameTxt.getText() + "' where cid=" + CustomerController.c.getCid()).executeUpdate();
                    firstnameTxt.setText("");
                }
                if (!lastnameTxt.getText().equals("")) {
                	con.prepareStatement("update customer set lastname='" + lastnameTxt.getText() + "' where cid=" + CustomerController.c.getCid()).executeUpdate();
                    lastnameTxt.setText("");
                }
                if (!addressTxt.getText().equals("")) {
                	con.prepareStatement("update customer set address='" + addressTxt.getText() + "' where cid=" + CustomerController.c.getCid()).executeUpdate();
                    addressTxt.setText("");
                }
                if (!rankTxt.getText().equals("")) {
                	con.prepareStatement("update customer set crank='" + rankTxt.getText() + "' where cid=" + CustomerController.c.getCid()).executeUpdate();
                    rankTxt.setText("");
                }
                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setTitle("DONE");
                a.setContentText("the customer details have been Updated");
                a.show();
    		}
    		else {
    			Alert b = new Alert(Alert.AlertType.ERROR);
                b.setTitle("MISSING DATA");
                b.setContentText("Please fill one field at least to make update on customer !!");
                b.show();
    		}
    		
    	}catch(Exception e) {
    		System.out.println(e);
    	}
    	
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		firstnameLabel.setText("First Name: " + CustomerController.c.getFirstname());
		lastnameLabel.setText("Last Name: " + CustomerController.c.getLastname());
		addressLabel.setText("Address: " + CustomerController.c.getAddress());
		rankLabel.setText("Rank: " + CustomerController.c.getRank());
	}

}
