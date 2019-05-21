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
public class AllProductsController implements Initializable {
    static int productAlreadyIn=0;
    static Product pp;
    ObservableList<Product> allproarr = FXCollections.observableArrayList();

    @FXML
    private Button insertBT;

    @FXML
    private TableView<Product> AllproTB;

    @FXML
    private TableColumn<Product, Integer> barcodeCT;

    @FXML
    private Button deleteBT;

    @FXML
    private Button backBT;

    @FXML
    private Button buyAllproductBT;

    @FXML
    private TextField searchTX;

    @FXML
    private TableColumn<Product, String> brandCT;

    @FXML
    private Button updateBT;

    @FXML
    private TableColumn<Product, String> sizeCT;

    @FXML
    private Button DetailesBT;
    @FXML
    private TableColumn<Product, String> productTypeCT;

    @FXML
    void buyAllproductBTact(ActionEvent event) throws IOException, SQLException {
        pp = AllproTB.getSelectionModel().getSelectedItem();
        Connection con=DBConnector.getConnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select * from product where barcode="+pp.getBarcode());
        while (rs.next()){
            productAlreadyIn=Integer.valueOf(rs.getString("barcode"));
        }
        System.out.println(productAlreadyIn);
        con.close();
        Parent root = FXMLLoader.load(getClass().getResource("BuyAProduct.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Buy Product Page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void searchTXact(KeyEvent event) {
        FilteredList<Product> fl = new FilteredList(allproarr, p -> true);
        searchTX.textProperty().addListener(((observable, oldvalue, newvalue) -> {
            fl.setPredicate(pr -> {
                if (newvalue == null || newvalue.isEmpty()) {
                    return true;
                }

                String typedText = newvalue.toLowerCase();
                if (String.valueOf(pr.getBarcode()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (pr.getSize().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (pr.getBrand().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }
                if (pr.getProductType().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                return false;

            });
            SortedList<Product> sortedList = new SortedList<>(fl);
            sortedList.comparatorProperty().bind(AllproTB.comparatorProperty());
            AllproTB.setItems(sortedList);
        }));
    }

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Home Page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void insertBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("InsertAllProduct.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Insert Product Page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void updateBTact(ActionEvent event) throws IOException {
        pp = AllproTB.getSelectionModel().getSelectedItem();
        Parent root = FXMLLoader.load(getClass().getResource("UpdateAllProduct.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Update Product Page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void deleteBTact(ActionEvent event) {
        Product p = AllproTB.getSelectionModel().getSelectedItem();
        try {
            Connection con = DBConnector.getConnection();
            con.prepareStatement("delete from allProducts where barcode =" + (p.getBarcode())).executeUpdate();

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        MkReafrsh();
    }

    void MkReafrsh() {
        allproarr.clear();
        try {
            Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from allProducts");
            while (rs.next()) {
                allproarr.add(new Product(rs.getString("size"), rs.getString("brand"), rs.getString("producttype"), Integer.valueOf(rs.getString("barcode"))));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        barcodeCT.setCellValueFactory(new PropertyValueFactory<Product, Integer>("barcode"));
        brandCT.setCellValueFactory(new PropertyValueFactory<Product, String>("brand"));
        sizeCT.setCellValueFactory(new PropertyValueFactory<Product, String>("size"));
        productTypeCT.setCellValueFactory(new PropertyValueFactory<Product, String>("productType"));
        AllproTB.setItems(FXCollections.observableArrayList());
        AllproTB.setItems(allproarr);
    }

    @FXML
    void DetailesBTact(ActionEvent event) throws SQLException {
        Product pp = AllproTB.getSelectionModel().getSelectedItem();
        String tot = "Supplier ID: \n";
        Connection con = DBConnector.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from supplier s,supplierhasproduct sp  where s.sid=sp.sid and sp.barcode=" + pp.getBarcode());

        while (rs.next()) {
            tot = tot + "ID = " + rs.getString("sid") + " / name = " + rs.getString("firstname") + " " + rs.getString("lastname") + " / priceperpeace = " + rs.getString("price") + "\n";
        }
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("the product detailes " + pp.getBarcode());
        a.setContentText(tot);
        a.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        MkReafrsh();
    }

}
