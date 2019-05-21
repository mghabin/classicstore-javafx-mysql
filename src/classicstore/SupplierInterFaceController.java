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
public class SupplierInterFaceController implements Initializable {

    static Supplier ss;
    @FXML
    private TableView<Supplier> supteable;
    ObservableList<Supplier> sup = FXCollections.observableArrayList();

    @FXML
    private TableColumn<Supplier, String> lastnameCT;

    @FXML
    private TableColumn<Supplier, Integer> idCT;

    @FXML
    private TableColumn<Supplier, String> firstnameCT;

    @FXML
    private TableColumn<Supplier, Integer> phonenumCT;

    @FXML
    private Button insertBT;

    @FXML
    private Button detailsBT;

    @FXML
    private Button deleteBT;

    @FXML
    private Button backBT;

    @FXML
    private TextField SearchTX;

    @FXML
    private Button updateBT;

    @FXML
    void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Home page");
        stage.show();
        backBT.getScene().getWindow().hide();

    }

    @FXML
    void detailsBTact(ActionEvent event) throws SQLException {
        Supplier pp = supteable.getSelectionModel().getSelectedItem();
        String tot = "products : \n";
        Connection con = DBConnector.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from allproducts p,supplierhasproduct sp  where p.barcode=sp.barcode and sp.sid=" + pp.getSupid());

        while (rs.next()) {
            tot = tot + "barcode = " + rs.getString("barcode") + " / brand = " + rs.getString("brand") + " / priceperpeace = " + rs.getString("sp.price")+ "\n";
        }
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("the product detailes " + pp.getSupid());
        a.setContentText(tot);
        a.show();
    }

    @FXML
    void insertBTact(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("InsertSupplier.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("insert supplier page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void updateBTact(ActionEvent event) throws IOException {

        ss = supteable.getSelectionModel().getSelectedItem();
        Parent root = FXMLLoader.load(getClass().getResource("UpDateSupplierInterFace.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Update Supplier page");
        stage.show();
        backBT.getScene().getWindow().hide();
    }

    @FXML
    void deleteBTact(ActionEvent event) throws SQLException {
        Supplier em = supteable.getSelectionModel().getSelectedItem();
        int i = em.getSupid();
        Connection con = DBConnector.getConnection();
        con.prepareStatement("update supplier set exist = 2 where sid =" + i + ";").executeUpdate();
        con.close();

        MkReafresh();

    }

    @FXML
    void searchTXact(KeyEvent event) {
        FilteredList<Supplier> fl = new FilteredList(sup, p -> true);
        SearchTX.textProperty().addListener(((observable, oldvalue, newvalue) -> {
            fl.setPredicate(pr -> {
                if (newvalue == null || newvalue.isEmpty()) {
                    return true;
                }

                String typedText = newvalue.toLowerCase();
                if (String.valueOf(pr.getSupid()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (pr.getLastname().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (pr.getFirstname().toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                if (String.valueOf(pr.getPhone()).toLowerCase().indexOf(typedText) != -1) {

                    return true;
                }

                return false;

            });
            SortedList<Supplier> sortedList = new SortedList<>(fl);
            sortedList.comparatorProperty().bind(supteable.comparatorProperty());
            supteable.setItems(sortedList);
        }));
    }

    void MkReafresh() {
        sup.clear();
        try {
            Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from supplier where exist = 1");
            while (rs.next()) {
                sup.add(new Supplier(Integer.valueOf(rs.getString("sid")), Integer.valueOf(rs.getString("phone")), rs.getString("firstname"), rs.getString("lastname")));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        idCT.setCellValueFactory(new PropertyValueFactory<Supplier, Integer>("supid"));
        phonenumCT.setCellValueFactory(new PropertyValueFactory<Supplier, Integer>("phone"));
        firstnameCT.setCellValueFactory(new PropertyValueFactory<Supplier, String>("firstname"));
        lastnameCT.setCellValueFactory(new PropertyValueFactory<Supplier, String>("lastname"));
        supteable.setItems(FXCollections.observableArrayList());
        supteable.setItems(sup);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        MkReafresh();
    }

}
