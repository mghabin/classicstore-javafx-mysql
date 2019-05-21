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
import java.util.logging.Level;
import java.util.logging.Logger;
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
import javafx.scene.control.CheckBox;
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
public class OrdersBoughtController implements Initializable {

    @FXML
    private TableView<OrderB> tableOrder;
    @FXML
    private TableColumn<OrderB, Integer> orderIDCT;
    @FXML
    private TableColumn<OrderB, String> dateInPutCT;
    @FXML
    private TableColumn<OrderB, Integer> employeeIDCT;
    @FXML
    private TableColumn<OrderB, Integer> supplierIDCT;
    @FXML
    private TableColumn<OrderB, Integer> invoiceCT;
    ObservableList<OrderB> obor = FXCollections.observableArrayList();
    @FXML
    private TextField searchTX;
    @FXML
    private CheckBox ORIDCB;
    @FXML
    private CheckBox DCB;
    @FXML
    private CheckBox ICB;
    @FXML
    private CheckBox EIDCB;
    @FXML
    private CheckBox SIDCB;

    void MkREF() {
        obor.clear();
        try {
            Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from orderb ob,invoiceb ib where ob.obid=ib.obid");
            while (rs.next()) {
                obor.add(new OrderB(Integer.valueOf(rs.getString("ob.obid")), Integer.valueOf(rs.getString("ob.eid")), Integer.valueOf(rs.getString("ob.sid")), Integer.valueOf(rs.getString("ib.price")), rs.getString("dayorder")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(OrdersBoughtController.class.getName()).log(Level.SEVERE, null, ex);
        }
        orderIDCT.setCellValueFactory(new PropertyValueFactory<OrderB, Integer>("orderID"));
        dateInPutCT.setCellValueFactory(new PropertyValueFactory<OrderB, String>("date"));
        employeeIDCT.setCellValueFactory(new PropertyValueFactory<OrderB, Integer>("employeeID"));
        supplierIDCT.setCellValueFactory(new PropertyValueFactory<OrderB, Integer>("supplierID"));
        invoiceCT.setCellValueFactory(new PropertyValueFactory<OrderB, Integer>("ivoice"));
        tableOrder.setItems(FXCollections.observableArrayList());
        tableOrder.setItems(obor);
    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        MkREF();
    }

    @FXML
    private void moreDetailesBTact(ActionEvent event) throws SQLException {
        
        OrderB opp = tableOrder.getSelectionModel().getSelectedItem();
        String empName = "Employee name: ";
        String supplierName = "Supplier name: ";
        String QuantityAndBarcode = "";
        String pprice = "";
        Connection con = DBConnector.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from employee em, orderb ob where ob.eid=em.eid and ob.obID=" + opp.getOrderID());
        while (rs.next()) {
            empName = empName + rs.getString("em.firstname") + " " + rs.getString("em.lastname");
        }
        rs = st.executeQuery("select * from supplier s, orderb ob where ob.sid=s.sid and ob.obID=" + opp.getOrderID());
        while (rs.next()) {
            supplierName = supplierName + rs.getString("s.firstname") + " " + rs.getString("s.lastname");
        }
        rs = st.executeQuery("select * from  detailsb m, orderb ob where ob.obid=m.obid and ob.obID=" + opp.getOrderID());
        while (rs.next()) {
            QuantityAndBarcode = QuantityAndBarcode + "Product Barcode: " + rs.getString("barcode") + " /Quantitiy: " + rs.getString("quantityBought") + "\n";
        }
        rs = st.executeQuery("select * from  invoiceb m, orderb ob where ob.obid=m.obid and ob.obID=" + opp.getOrderID());
        while (rs.next()) {
            pprice = "Totle Price = " + rs.getString("price");
        }

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("More Detailes");
        a.setContentText("this Order made in:" + opp.getDate() + "\n" + empName + "\n" + supplierName + "\n" + QuantityAndBarcode + "\n" + pprice);
        a.show();

    }

    @FXML
    private void backBTact(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("HOME Page");
        stage.show();
        searchTX.getScene().getWindow().hide();
    }

    @FXML
    private void SearchTXact(KeyEvent event) {
    	
    	FilteredList<OrderB> filterData = new FilteredList<>(obor, p -> true);
        searchTX.textProperty().addListener((obsevable, oldvalue, newvalue) -> {
            filterData.setPredicate(pers -> {

                if (newvalue == null || newvalue.isEmpty()) {
                    return true;
                }
                String typedText = newvalue.toLowerCase();
                if (String.valueOf(pers.getOrderID()).toLowerCase().indexOf(typedText) != -1&&ORIDCB.isSelected()) {

                    return true;
                }
                if (String.valueOf(pers.getIvoice()).toLowerCase().indexOf(typedText) != -1&&ICB.isSelected()) {

                    return true;
                }
                if (String.valueOf(pers.getEmployeeID()).toLowerCase().indexOf(typedText) != -1&&EIDCB.isSelected()) {

                    return true;
                }
                if (String.valueOf(pers.getSupplierID()).toLowerCase().indexOf(typedText) != -1&&SIDCB.isSelected()) {

                    return true;
                }
                if (pers.getDate().toLowerCase().indexOf(typedText) != -1&&DCB.isSelected()) {

                    return true;
                }

                return false;
            });
            SortedList<OrderB> sortedList = new SortedList<>(filterData);
            sortedList.comparatorProperty().bind(tableOrder.comparatorProperty());
            tableOrder.setItems(sortedList);

        });
    }

}
