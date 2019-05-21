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
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 */
public class BuyAProductController implements Initializable {

    @FXML
    private TableView<SupplierHasProduct> tablehold;

    @FXML
    private TableColumn<SupplierHasProduct, String> firstnameCT;

    @FXML
    private TableColumn<SupplierHasProduct, Integer> IDCT;

    @FXML
    private TableColumn<SupplierHasProduct, Integer> phoneCT;

    @FXML
    private TableColumn<SupplierHasProduct, String> lastnameCT;

    @FXML
    private TableColumn<SupplierHasProduct, Integer> priceCT;

    ObservableList<SupplierHasProduct> obb = FXCollections.observableArrayList();

    @FXML
    private DatePicker date;

    @FXML
    private TextField priceTX;

    @FXML
    private Label barcodeLB;

    @FXML
    private Button buyBT;

    @FXML
    private Label sizeLB;

    @FXML
    private TextField QuantityTX;

    @FXML
    private TextField SearchTX;

    @FXML
    private Button backBT;
    @FXML
    private Label priceLB;
    
    

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("AllProducts.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Product Page");
        stage.show();
        backBT.getScene().getWindow().hide();

    }

    @FXML
    void SearchTXact(KeyEvent event) {
        FilteredList<SupplierHasProduct> fl = new FilteredList(obb, p -> true);
        SearchTX.textProperty().addListener(((observable, oldvalue, newvalue) -> {
            fl.setPredicate(pr -> {
                if (newvalue == null || newvalue.isEmpty()) {
                    return true;
                }

                String typedText = newvalue.toLowerCase();
                if (String.valueOf(pr.getSupplierID()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (pr.getFirstname().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (pr.getLastname().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }
                if (String.valueOf(pr.getPhone()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }
                if (String.valueOf(pr.getPrice()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                return false;

            });
            SortedList<SupplierHasProduct> sortedList = new SortedList<>(fl);
            sortedList.comparatorProperty().bind(tablehold.comparatorProperty());
            tablehold.setItems(sortedList);
        }));
    }

    @FXML
    void buyBTact(ActionEvent event) {
        
        String g = "1";
        try {
            if (!QuantityTX.getText().equals("") && !date.getValue().equals(null)) {

                SupplierHasProduct pp = tablehold.getSelectionModel().getSelectedItem();
                Connection con = DBConnector.getConnection();
                Statement s = con.createStatement();
                ResultSet rs = s.executeQuery("select max(obid) as mx from orderb");

                while (rs.next()) {
                    g = rs.getString("mx");
                }
                if (g == null) {
                    g = "1";
                } else {
                    g = String.valueOf(Integer.valueOf(g) + 1);
                }
                int priceOfTheOrder = (new Integer(pp.getPrice())) * (Integer.valueOf(QuantityTX.getText()));

                String datee = String.valueOf(date.getValue());

                con.prepareStatement("insert into orderb(obid,dayorder,eid,sid) values (" + Integer.valueOf(g) + ",'" + datee + "'," + LogInController.employeeID + "," + pp.getSupplierID() + ");").executeUpdate();
                con.prepareStatement("insert into detailsb(obid,barcode,quantityBought) values (" + Integer.valueOf(g) + "," + AllProductsController.pp.getBarcode() + "," + Integer.valueOf(QuantityTX.getText()) + ");").executeUpdate();
                con.prepareStatement("insert into invoiceb(obid,price) values (" + Integer.valueOf(g) + "," + Integer.valueOf(priceOfTheOrder) + ");").executeUpdate();
                int ishere = 0;
                int quantwas = 0;
                Statement st1 = con.createStatement();
                ResultSet rs1 = st1.executeQuery("select * from product where barcode=" + AllProductsController.pp.getBarcode());

                while (rs1.next()) {
                    ishere = Integer.valueOf(rs1.getString("barcode"));
                    quantwas = Integer.valueOf(rs1.getString("quantity"));
                }
                if (ishere == 0) {
                    if (!priceTX.getText().equals("")&&pp.getPrice()<Integer.valueOf(priceTX.getText())) {
                        
                        con.prepareStatement("insert into product(barcode,size,brand,price,quantity,producttype,exist) values (" + AllProductsController.pp.getBarcode() + ",'" + AllProductsController.pp.getSize() + "','" + AllProductsController.pp.getBrand() + "'," + priceTX.getText() + "," + QuantityTX.getText() + ",'" + AllProductsController.pp.getProductType() + "',1);").executeUpdate();
                        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
                        a.setTitle("you have make an order with invoice done");
                        a.setContentText("you have make an order with invoice done\nproducctbarcode=" + AllProductsController.pp.getBarcode() + "\nquantity=" + QuantityTX.getText() + "orderPrice=" + priceOfTheOrder);
                        
                        QuantityTX.setText("");
                        priceTX.setText("");
                        Parent root = FXMLLoader.load(getClass().getResource("AllProducts.fxml"));
                        Scene scene = new Scene(root);
                        Stage stage = new Stage();
                        stage.setScene(scene);
                        stage.setTitle("Product Page");
                        stage.show();
                        backBT.getScene().getWindow().hide();
                        a.show();
                         AllProductsController.pp.setBarcode(0);
                    } else {
                        Alert a = new Alert(Alert.AlertType.ERROR);
                        a.setTitle("Make sure that price is filed");
                        a.setContentText("Make sure that price is filed becase it is a new product or the price is less than supplier price");
                        a.show();
                    }
                } else {

                    int quntis = quantwas + Integer.valueOf(QuantityTX.getText());
                    con.prepareStatement("update product set quantity=" + String.valueOf(quntis) + " where barcode=" + ishere + ";").executeUpdate();
                    Alert a = new Alert(Alert.AlertType.CONFIRMATION);
                    a.setTitle("you have make an order with invoice done");
                    a.setContentText("you have make an order with invoice done\nproducctbarcode=" + AllProductsController.pp.getBarcode() + "\nquantity=" + QuantityTX.getText() + "orderPrice=" + priceOfTheOrder);
                    
                    QuantityTX.setText("");
                    Parent root = FXMLLoader.load(getClass().getResource("AllProducts.fxml"));
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);
                    stage.setTitle("Product Page");
                    stage.show();
                    
                    backBT.getScene().getWindow().hide();
                    a.show();
                    AllProductsController.pp.setBarcode(0);
                }

                con.close();
            } else {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setTitle("Make sure that Quantity is filed");
                a.setContentText("Make sure that Quantity is filed");
                a.show();
            }

        } catch (Exception e) {
            System.out.println("yes");
            System.out.println(e);
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setTitle("Make sure that you chose the supplier");
            a.setContentText("Make sure that you chose the supplier or the date");
            a.show();
        }
    }

    void MkRefreash() {
        obb.clear();
        try {
            Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from supplierhasproduct sp, supplier s where sp.sid=s.sid and sp.barcode =" + AllProductsController.pp.getBarcode() + " and s.exist =1");
            while (rs.next()) {
                obb.add(new SupplierHasProduct(Integer.valueOf(rs.getString("sid")), rs.getString("firstname"), rs.getString("lastname"), Integer.valueOf(rs.getString("price")), Integer.valueOf(rs.getString("phone"))));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        IDCT.setCellValueFactory(new PropertyValueFactory<SupplierHasProduct, Integer>("SupplierID"));
        firstnameCT.setCellValueFactory(new PropertyValueFactory<SupplierHasProduct, String>("firstname"));
        lastnameCT.setCellValueFactory(new PropertyValueFactory<SupplierHasProduct, String>("lastname"));
        phoneCT.setCellValueFactory(new PropertyValueFactory<SupplierHasProduct, Integer>("phone"));
        priceCT.setCellValueFactory(new PropertyValueFactory<SupplierHasProduct, Integer>("price"));
        tablehold.setItems(FXCollections.observableArrayList());
        tablehold.setItems(obb);

    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        MkRefreash();
        barcodeLB.setText("barcode = " + AllProductsController.pp.getBarcode());
        sizeLB.setText("size = " + AllProductsController.pp.getSize());
        if (AllProductsController.productAlreadyIn != 0) {
            priceLB.setVisible(false);
            priceTX.setVisible(false);
        } else {
            priceLB.setVisible(true);
            priceTX.setVisible(true);
        }
    }

}
