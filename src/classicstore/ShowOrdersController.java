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

import javafx.beans.property.SimpleIntegerProperty;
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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;


public class ShowOrdersController implements Initializable {
	
	 public static Integer os;
	 @FXML
	    private TableView<Orders> tableOrder;

	    @FXML
	    private TableColumn<Orders, Integer> OID;

	    @FXML
	    private TableColumn<Orders, String> ODATE;

	    @FXML
	    private TableColumn<Orders, Integer> CID;

	    @FXML
	    private TableColumn<Orders, Integer> EID;
	    
	    @FXML
	    private TableColumn<Orders, Integer> TotalPrice;

	    @FXML
	    private Button invoiceBTN;

	    @FXML
	    private Button backordersBTN;

	    @FXML
	    private Button backhomeBTN;

	    @FXML
	    private TextField searchTX;
	    
	    ObservableList<Orders> ob = FXCollections.observableArrayList();

	    
	    

	    @FXML
	    void backhomeOnAct(ActionEvent event) throws IOException {
	    	Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
	        Scene scene = new Scene(root);
	        Stage stage = new Stage();
	        stage.setScene(scene);
	        stage.setTitle("HOME PAGE");
	        stage.show();
	        backhomeBTN.getScene().getWindow().hide();
	    }

	    @FXML
	    void backordersOnAct(ActionEvent event) throws IOException {
	    	Parent root = FXMLLoader.load(getClass().getResource("orders.fxml"));
	        Scene scene = new Scene(root);
	        Stage stage = new Stage();
	        stage.setScene(scene);
	        stage.setTitle("SELLING ORDERS PAGE");
	        stage.show();
	        backordersBTN.getScene().getWindow().hide();
	    }
	    
	    

	    @FXML
	    void invoiceOnAct(ActionEvent event) throws IOException {
	    	os = tableOrder.getSelectionModel().getSelectedItem().getOsid();
	    	Parent root = FXMLLoader.load(getClass().getResource("Invoices.fxml"));
	        Scene scene = new Scene(root);
	        Stage stage = new Stage();
	        stage.setScene(scene);
	        stage.show();
	        stage.setTitle("INVOICE FOR CUSTOMER");
	        //backBTN.getScene().getWindow().hide();
	    }
	    
	    
	    @FXML
	    void SearchTXonrel(KeyEvent event) {
	    	//personList is table setter getter
	        FilteredList<Orders> filterData = new FilteredList<>(ob, p -> true);
	        searchTX.textProperty().addListener((obsevable, oldvalue, newvalue) -> {
	            filterData.setPredicate(pers -> {

	                if (newvalue == null || newvalue.isEmpty()) {
	                    return true;
	                }
	                String typedText = newvalue.toLowerCase();
	                if (String.valueOf(pers.getOsid()).toLowerCase().indexOf(typedText) != -1) {

	                    return true;
	                }
	                if (pers.getDayorder().toLowerCase().indexOf(typedText) != -1) {

	                    return true;
	                }
	                
	                if (String.valueOf(pers.getEid()).toLowerCase().indexOf(typedText) != -1) {

	                    return true;
	                }
	                if (String.valueOf(pers.getCid()).toLowerCase().indexOf(typedText) != -1) {

	                    return true;
	                }
	                
	                if (String.valueOf(pers.getTotalprice()).toLowerCase().indexOf(typedText) != -1) {

	                    return true;
	                }

	                return false;
	            });
	            SortedList<Orders> sortedList = new SortedList<>(filterData);
	            sortedList.comparatorProperty().bind(tableOrder.comparatorProperty());
	            tableOrder.setItems(sortedList);

	        });
	    }

	    void makeRF() {
	        ob.clear();
	        try {
	            Connection con = DBConnector.getConnection();
	            Statement st = con.createStatement();
	            ResultSet rez = st.executeQuery("select o.osid,o.dayorder,o.eid,o.cid,i.price\r\n" + 
	            		"from orders o,invoices i \r\n" + 
	            		"where o.osid = i.osid;");
	            while (rez.next()) {
	            	ob.add(new Orders(Integer.valueOf(rez.getString("osid")), rez.getString("dayorder"), Integer.valueOf(rez.getString("eid")), Integer.valueOf(rez.getString("cid")), Integer.valueOf(rez.getString("price"))));	            		
	            	
	            }
	            
	              

	        } catch (Exception ex) {
	            System.out.println(ex);
	        }

	        OID.setCellValueFactory(new PropertyValueFactory<Orders, Integer>("osid"));
	        ODATE.setCellValueFactory(new PropertyValueFactory<Orders, String>("dayorder"));
	        CID.setCellValueFactory(new PropertyValueFactory<Orders, Integer>("cid"));
	        EID.setCellValueFactory(new PropertyValueFactory<Orders, Integer>("eid"));
	        TotalPrice.setCellValueFactory(new PropertyValueFactory<Orders, Integer>("totalprice"));
	        
	        tableOrder.setItems(FXCollections.observableArrayList());
	        tableOrder.setItems(ob);
	    }
	    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    	makeRF();
    }

}
