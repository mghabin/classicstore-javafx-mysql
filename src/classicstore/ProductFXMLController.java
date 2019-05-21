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
public class ProductFXMLController implements Initializable {

    static Product p;

    @FXML
    private TableView<Product> proTable;

    @FXML
    private TableColumn<Product, String> brandCT;

    @FXML
    private TableColumn<Product, Integer> priceCT;

    @FXML
    private TableColumn<Product, Integer> barcodeCT;

    @FXML
    private TableColumn<Product, Integer> quantCT;

    @FXML
    private TableColumn<Product, String> sizeCT;

    @FXML
    private TableColumn<Product, String> ProductTypeCT;

    ObservableList<Product> product = FXCollections.observableArrayList();

    @FXML
    private Button insertBT;

    @FXML
    private Button deleteBT;

    @FXML
    private Button backBT;

    @FXML
    private TextField searchTX;

    @FXML
    private Button updateBT;

    @FXML
    void backBTact(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("home Page");
        stage.show();
        backBT.getScene().getWindow().hide();

    }

    @FXML
    void updateBTact(ActionEvent event) throws IOException {
        p = proTable.getSelectionModel().getSelectedItem();
        Parent root = FXMLLoader.load(getClass().getResource("UpDateProduct.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("edit Page");
        stage.show();
        backBT.getScene().getWindow().hide();

    }

    @FXML
    void deleteBTact(ActionEvent event) {
        Product p = proTable.getSelectionModel().getSelectedItem();
        try {
            Connection con = DBConnector.getConnection();
            con.prepareStatement("update product set exist = 2 where barcode =" + (p.getBarcode())).executeUpdate();

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        mkrefresh();
    }

    @FXML
    void insertBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("InsertProduct.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Insert Product Page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    void mkrefresh() {
        product.clear();
        try {
            Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from product where exist = 1");
            while (rs.next()) {
                product.add(new Product(rs.getString("size"), rs.getString("brand"), rs.getString("productType"), Integer.valueOf(rs.getString("price")), Integer.valueOf(rs.getString("barcode")), Integer.valueOf(rs.getString("quantity"))));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
        barcodeCT.setCellValueFactory(new PropertyValueFactory<Product, Integer>("barcode"));
        brandCT.setCellValueFactory(new PropertyValueFactory<Product, String>("brand"));
        sizeCT.setCellValueFactory(new PropertyValueFactory<Product, String>("size"));
        priceCT.setCellValueFactory(new PropertyValueFactory<Product, Integer>("price"));
        quantCT.setCellValueFactory(new PropertyValueFactory<Product, Integer>("quantity"));
        ProductTypeCT.setCellValueFactory(new PropertyValueFactory<Product, String>("productType"));
        proTable.setItems(FXCollections.observableArrayList());
        proTable.setItems(product);
    }

    @FXML
    void searchTXact(KeyEvent event) {
        FilteredList<Product> fl = new FilteredList(product, p -> true);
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

                if (String.valueOf(pr.getPrice()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (String.valueOf(pr.getQuantity()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }
                if (pr.getProductType().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                return false;

            });
            SortedList<Product> sortedList = new SortedList<>(fl);
            sortedList.comparatorProperty().bind(proTable.comparatorProperty());
            proTable.setItems(sortedList);
        }));

    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (!"admin".equalsIgnoreCase(LogInController.JOPPOS)) {
            insertBT.setVisible(false);
            deleteBT.setVisible(false);
            updateBT.setVisible(false);
        }
        mkrefresh();

    }

}
