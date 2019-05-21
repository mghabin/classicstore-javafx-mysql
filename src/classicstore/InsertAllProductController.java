/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.*;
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
public class InsertAllProductController implements Initializable {

	@FXML
	private Button insertBT;

	@FXML
	private TextField barcodeTX;

	@FXML
	private Label SupplierLB11;

	@FXML
	private Button showBT;

	@FXML
	private TextField priceTX1;

	@FXML
	private TextField priceTX11;

	@FXML
	private TextField SupplierTX;

	@FXML
	private Button show2BT;

	@FXML
	private Label SupplierLB1;

	@FXML
	private Label SupplierLB;

	@FXML
	private TextField priceTX;

	@FXML
	private TextField SupplierTX11;

	@FXML
	private Button show2BT1;

	@FXML
	private TextField sizeTX;

	@FXML
	private Button backBT;

	@FXML
	private TextField SupplierTX1;

	@FXML
	private TextField brandTX;

	@FXML
	private TextField productTypeTX;

	@FXML
	void showBTact(ActionEvent event) {
		SupplierLB.setVisible(true);
		SupplierTX.setVisible(true);
		priceTX.setVisible(true);
		showBT.setVisible(false);

	}

	@FXML
	void backBTact(ActionEvent event) throws IOException {
		Parent p = FXMLLoader.load(getClass().getResource("AllProducts.fxml"));
		Scene s1 = new Scene(p);
		Stage s2 = new Stage();
		s2.setScene(s1);
		s2.show();
		s2.setTitle("Product Resorse");
		backBT.getScene().getWindow().hide();
	}

	@FXML
	void show2BT1act(ActionEvent event) {
		SupplierLB11.setVisible(true);
		SupplierTX11.setVisible(true);
		priceTX11.setVisible(true);
		show2BT1.setVisible(false);
	}

	@FXML
	void show2BTact(ActionEvent event) {
		SupplierLB1.setVisible(true);
		SupplierTX1.setVisible(true);
		priceTX1.setVisible(true);
		show2BT.setVisible(false);
	}

	@FXML
	void insertBTact(ActionEvent event) throws SQLException {
		if (!SupplierTX.getText().equals("") || !SupplierTX1.getText().equals("")
				|| !SupplierTX11.getText().endsWith("")) {
			if (!brandTX.getText().equals("") && !barcodeTX.getText().equals("") && !sizeTX.getText().equals("")
					&& !priceTX.getText().equals("")) {
				int[] isexist = new int[300];
				int k = 0;
				Product temp = new Product(sizeTX.getText(), brandTX.getText(), productTypeTX.getText(),
						Integer.valueOf(barcodeTX.getText()));
				Connection con = DBConnector.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery("select * from supplier  where exist = 1 ;");
				while (rs.next()) {
					isexist[k] = Integer.valueOf(rs.getString("sid"));
					k++;
				}
				con.prepareStatement("insert into allProducts(barcode,size,brand,producttype,Exist) values ("
						+ temp.getBarcode() + ",'" + temp.getSize() + "','" + temp.getBrand() + "','"
						+ temp.getProductType() + "',1)").executeUpdate();
				try {
					if (!SupplierTX.getText().equals("")) {
						int thireexist = 0;
						for (int i = 0; i < isexist.length; i++) {
							if (isexist[i] == Integer.valueOf(SupplierTX.getText())) {
								con.prepareStatement("insert into supplierhasproduct(sid,barcode,price) values("
										+ Integer.valueOf(SupplierTX.getText()) + "," + temp.getBarcode() + ","
										+ Integer.valueOf(priceTX.getText()) + ");").executeUpdate();
								thireexist++;
							}

						}
						if (thireexist < 1) {
							Alert a = new Alert(Alert.AlertType.ERROR);
							a.setTitle("ERROR!!");
							a.setContentText("this supplier is no longer here !!!");
							a.show();
						}
					}
					if (!SupplierTX1.getText().equals("")) {
						int thireexist = 0;
						for (int i = 0; i < isexist.length; i++) {
							if (isexist[i] == Integer.valueOf(SupplierTX1.getText())) {
								con.prepareStatement("insert into supplierhasproduct(sid,barcode,price) values("
										+ Integer.valueOf(SupplierTX1.getText()) + "," + temp.getBarcode() + ","
										+ Integer.valueOf(priceTX1.getText()) + ");").executeUpdate();
								thireexist++;
							}

						}
						if (thireexist < 1) {
							Alert a = new Alert(Alert.AlertType.ERROR);
							a.setTitle("ERROR!!");
							a.setContentText("this supplier is no longer here !!!");
							a.show();
						}
						
					}
					if (!SupplierTX11.getText().equals("")) {
						int thireexist = 0;
						for (int i = 0; i < isexist.length; i++) {
							if (isexist[i] == Integer.valueOf(SupplierTX11.getText())) {
								con.prepareStatement("insert into supplierhasproduct(sid,barcode,price) values("
										+ Integer.valueOf(SupplierTX11.getText()) + "," + temp.getBarcode() + ","
										+ Integer.valueOf(priceTX11.getText()) + ");").executeUpdate();
								thireexist++;
							}

						}
						if (thireexist < 1) {
							Alert a = new Alert(Alert.AlertType.ERROR);
							a.setTitle("ERROR!!");
							a.setContentText("this supplier is no longer here !!!");
							a.show();
						}
					}
					brandTX.setText("");
					barcodeTX.setText("");
					sizeTX.setText("");
					productTypeTX.setText("");
					SupplierTX.setText("");
					SupplierTX1.setText("");
					SupplierTX11.setText("");
					priceTX.setText("");
					priceTX1.setText("");
					priceTX11.setText("");
					Alert a = new Alert(Alert.AlertType.CONFIRMATION);
					a.setTitle("Done");
					a.setContentText("the product has been added");
					a.show();

				} catch (Exception e) {
					Alert a = new Alert(Alert.AlertType.ERROR);
					a.setTitle("Erorr");
					a.setContentText("make sure that the Supplier ID is valed \n" + "the product has been added");
					a.show();
				}

			} else {
				Alert a = new Alert(Alert.AlertType.ERROR);
				a.setTitle("Erorr");
				a.setContentText("you have to fill the fields");
				a.show();
			}
		} else {
			Alert a = new Alert(Alert.AlertType.ERROR);
			a.setTitle("Erorr");
			a.setContentText("you have to add one supplier at lest.");
			a.show();
		}
	}

	@Override
	public void initialize(URL url, ResourceBundle rb) {
		SupplierLB.setVisible(false);
		SupplierTX.setVisible(false);
		SupplierLB1.setVisible(false);
		SupplierTX1.setVisible(false);
		SupplierLB11.setVisible(false);
		SupplierTX11.setVisible(false);
		priceTX.setVisible(false);
		priceTX1.setVisible(false);
		priceTX11.setVisible(false);

	}

}
