/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

import javafx.fxml.Initializable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;


public class InvoicesController implements Initializable {
    
	@FXML
    private AnchorPane InvoicesController;
	
	@FXML
    private TableView<Invoices> tableInvoice;
	
	@FXML
    private TableColumn<Invoices, Integer> PBarcode;

    @FXML
    private TableColumn<Invoices, String> PBrand;

    @FXML
    private TableColumn<Invoices, String> PType;

    @FXML
    private TableColumn<Invoices, String> PSize;

    @FXML
    private TableColumn<Invoices, Integer> PPrice;

    @FXML
    private TableColumn<Invoices, Integer> PQuantity;

    @FXML
    private TableColumn<Invoices, Integer> PTotal;

    @FXML
    private Label TOTAL;

    @FXML
    private Label InvoiceDate;

    @FXML
    private Label InvoiceId;
    
    @FXML
    private Label CID;

    @FXML
    private Label EID;
 
    ObservableList<Invoices> ob = FXCollections.observableArrayList();
	
	
	
	
    void makeRF() {
        ob.clear();
        try {
            Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            ResultSet rez = st.executeQuery("select d.barcode,p.brand,p.producttype,p.size,p.price,d.quantitysoled\r\n" + 
            		"from product p,orders o,invoices i,detailss d,customer c,employee e\r\n" + 
            		"where d.osid = o.osid &&\r\n" + 
            		"	  d.barcode = p.barcode &&\r\n" + 
            		"      i.osid = o.osid &&\r\n" + 
            		"      o.cid = c.cid &&\r\n" + 
            		"      o.eid = e.eid &&\r\n" + 
            		"      o.osid = " + ShowOrdersController.os + ";");
            while (rez.next()) {
                ob.add(new Invoices(Integer.valueOf(rez.getString("barcode")), rez.getString("brand"), rez.getString("producttype"), rez.getString("size"), Integer.valueOf(rez.getString("price")), Integer.valueOf(rez.getString("quantitysoled")), Integer.valueOf(rez.getString("price")) * Integer.valueOf(rez.getString("quantitysoled"))));
            }
            
            String s = null;
            rez = st.executeQuery("select i.price\r\n" + 
            		"from invoices i,orders o\r\n" + 
            		"where i.osid = o.osid &&\r\n" + 
            		"	  i.osid = " + ShowOrdersController.os + ";");
            while(rez.next()) {
            	s = rez.getString("price");
            }
            TOTAL.setText(s);
            
            
            s = null;
            rez = st.executeQuery("select i.daysell\r\n" + 
            		"from invoices i,orders o\r\n" + 
            		"where i.osid = o.osid &&\r\n" + 
            		"	  i.osid = " + ShowOrdersController.os + ";");
            while(rez.next()) {
            	s = rez.getString("daysell");
            }
            InvoiceDate.setText(s);
            
            
            s = null;
            rez = st.executeQuery("select i.isid\r\n" + 
            		"from invoices i,orders o\r\n" + 
            		"where i.osid = o.osid &&\r\n" + 
            		"	  i.osid = " + ShowOrdersController.os + ";");
            while(rez.next()) {
            	s = rez.getString("isid");
            }
            InvoiceId.setText(s);
            
            
            String l = null;           
            s = null;
            
            rez = st.executeQuery("select e.firstname,e.lastname\r\n" + 
            		"from orders o,invoices i,employee e,customer c\r\n" + 
            		"where i.osid = o.osid &&\r\n" + 
            		"	  o.cid = c.cid &&\r\n" + 
            		"      o.eid = e.eid &&\r\n" + 
            		"      i.isid = " + Integer.valueOf(InvoiceId.getText()) + ";");
            while(rez.next()) {
            	s = rez.getString("firstname");
            	l = rez.getString("lastname");
            }
            
            EID.setText(s+" "+l);
            
            s = null;
            l = null;
            rez = st.executeQuery("select c.firstname,c.lastname\r\n" + 
            		"from orders o,invoices i,employee e,customer c\r\n" + 
            		"where i.osid = o.osid &&\r\n" + 
            		"	  o.cid = c.cid &&\r\n" + 
            		"      o.eid = e.eid &&\r\n" + 
            		"      i.isid = " + Integer.valueOf(InvoiceId.getText()) + ";");
            while(rez.next()) {
            	s = rez.getString("firstname");
            	l = rez.getString("lastname");
            }
            CID.setText(s+" "+l);
            con.close();
            
        } catch (Exception ex) {
            System.out.println(ex);
        }
        PBarcode.setCellValueFactory(new PropertyValueFactory<Invoices, Integer>("productbarcode"));
        PBrand.setCellValueFactory(new PropertyValueFactory<Invoices, String>("brand"));
        PType.setCellValueFactory(new PropertyValueFactory<Invoices, String>("typeofproduct"));
        PSize.setCellValueFactory(new PropertyValueFactory<Invoices, String>("size"));
        PPrice.setCellValueFactory(new PropertyValueFactory<Invoices, Integer>("unitprice"));
        PQuantity.setCellValueFactory(new PropertyValueFactory<Invoices, Integer>("quantity"));
        PTotal.setCellValueFactory(new PropertyValueFactory<Invoices, Integer>("total"));
        tableInvoice.setItems(FXCollections.observableArrayList());
        tableInvoice.setItems(ob);
    }
    
        



    @Override
    public void initialize(URL url, ResourceBundle rb) {
		makeRF();
    }
    
//	@Override
//	public void initialize(URL location, ResourceBundle resources) {
//		// TODO Auto-generated method stub
//		System.out.println("ahmad");
//		makeRF();
//		System.out.println("mohammad");
//	}
    
}
