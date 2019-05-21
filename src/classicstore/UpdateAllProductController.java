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
import java.sql.SQLException;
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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 */
public class UpdateAllProductController implements Initializable {

    @FXML
    private Button deletesuppBT;

    @FXML
    private Label brandLB;

    @FXML
    private Label sizeLB;

    @FXML
    private Label SupplierLB2;

    @FXML
    private Button updateBT;

    @FXML
    private Label SupplierLB1;

    @FXML
    private TextField priceTX;

    @FXML
    private TextField sizeTX;

    @FXML
    private Button insertmoresuppBT;

    @FXML
    private Button backBT;

    @FXML
    private Label titleLB;

    @FXML
    private TextField SupplierTX1;

    @FXML
    private TextField brandTX;

    @FXML
    private TextField SupplierTX2;
    @FXML
    private Label productTypeLB;
    @FXML
    private TextField productTypeTX;

    @FXML
    void deletesuppBTact(ActionEvent event) {
        SupplierTX1.setVisible(true);
        SupplierLB1.setVisible(true);
        deletesuppBT.setVisible(false);
    }

    @FXML
    void insertmoresuppBTact(ActionEvent event) {
        SupplierTX2.setVisible(true);
        SupplierLB2.setVisible(true);
        priceTX.setVisible(true);
        insertmoresuppBT.setVisible(false);
    }

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("AllProducts.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Products page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void updateBTact(ActionEvent event) {
        if (!brandTX.getText().equals("") || !sizeTX.getText().equals("") || !priceTX.getText().equals("") || !SupplierTX1.getText().equals("") || !SupplierTX2.getText().equals("")) {
            try {
                Connection con = DBConnector.getConnection();
                if (!brandTX.getText().equals("")) {
                    con.prepareStatement("update allproducts set brand='" + brandTX.getText() + "' where barcode=" + AllProductsController.pp.getBarcode() + ";").executeUpdate();
                    brandTX.setText("");
                }
                if (!sizeTX.getText().equals("")) {
                    con.prepareStatement("update allproducts set size='" + sizeTX.getText() + "' where barcode=" + AllProductsController.pp.getBarcode() + ";").executeUpdate();
                    sizeTX.setText("");
                }
                if (!productTypeTX.getText().equals("")) {
                    con.prepareStatement("update allproducts set producttype='" + productTypeTX.getText() + "' where barcode=" + AllProductsController.pp.getBarcode() + ";").executeUpdate();
                    productTypeTX.setText("");
                }

                if (!SupplierTX1.getText().equals("")) {//delete
                    con.prepareStatement("delete from supplierhasproduct where sid =" + SupplierTX1.getText() + " and barcode= " + AllProductsController.pp.getBarcode() + ";").executeUpdate();
                    SupplierTX1.setText("");
                }
                if (!SupplierTX2.getText().equals("")) {//insert
                	int[] isexist = new int[300];
    				int k = 0;
    				
    				Statement st = con.createStatement();
    				ResultSet rs = st.executeQuery("select * from supplier  where exist = 1 ;");
    				while (rs.next()) {
    					isexist[k] = Integer.valueOf(rs.getString("sid"));
    					k++;
    				}
    				int thireexist = 0;
					for (int i = 0; i < isexist.length; i++) {
						if (isexist[i] == Integer.valueOf(SupplierTX2.getText())) {
							con.prepareStatement("insert into supplierhasproduct(sid,barcode,price) values(" + SupplierTX2.getText() + "," + AllProductsController.pp.getBarcode() + "," + Integer.valueOf(priceTX.getText()) + ");").executeUpdate();
		                    SupplierTX2.setText("");
		                    priceTX.setText("");
							thireexist++;
						}

					}
					if (thireexist < 1) {
						Alert a = new Alert(Alert.AlertType.ERROR);
						a.setTitle("ERROR!!");
						a.setContentText("this supplier is no longer here !!!");
						a.show();
						
					}
//                    SupplierTX2.setText("");
//                    priceTX.setText("");
                }
                Alert a = new Alert(Alert.AlertType.CONFIRMATION);
                a.setTitle("Done");
                a.setContentText("updating Done");
                a.show();
            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setTitle("ERORR");
                a.setContentText("something ERORR");
                a.show();
                System.out.println(e);

            }

        } else {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("ERORR");
            a.setContentText("you have to fill some thing");
            a.show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        SupplierLB1.setVisible(false);
        SupplierLB2.setVisible(false);
        SupplierTX1.setVisible(false);
        SupplierTX2.setVisible(false);
        priceTX.setVisible(false);
        brandLB.setText("Brand : " + AllProductsController.pp.getBrand());
        sizeLB.setText("Size : " + AllProductsController.pp.getSize());
        titleLB.setText("Updating " + AllProductsController.pp.getBarcode());
        productTypeLB.setText("p.t: " + AllProductsController.pp.getProductType());

    }

}
