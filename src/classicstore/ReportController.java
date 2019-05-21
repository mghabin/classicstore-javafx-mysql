package classicstore;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class ReportController implements Initializable{

    @FXML
    private Button showreportBTN;
    
    @FXML
    private Button backBTN;

    @FXML
    private Label productssalesLabel;

    @FXML
    private Label costofgoodsLabel;

    @FXML
    private Label numofordersLabel;

    @FXML
    private Label productpurchasesLabel;

    @FXML
    private Label freightcostLabel;

    @FXML
    private Label costofgoodssoldLabel;

    @FXML
    private Label itemssoldLabel;

    @FXML
    private Label numofcustomersLabel;

    @FXML
    private Label avgordervalueLabel;

    @FXML
    private Label numofsuppliersLabel;

    @FXML
    private Label availableproductsLabel;

    @FXML
    private Label numofemployeeLabel;

    @FXML
    private Label maxordervaluebyLabel;

    @FXML
    private Label netincomeLabel;

    @FXML
    private DatePicker datefrom;

    @FXML
    private DatePicker dateto;

    @FXML
    void showreportOnAct(ActionEvent event) {
    	System.out.println(datefrom.getPromptText()); 
    	try {
    		LocalDate datefromd;
    		LocalDate datetod;
    		datefromd = datefrom.getValue();
    		datetod = dateto.getValue();
    		
    		System.out.println(datefromd); 
    		System.out.println(datetod); 
    		
    		Connection con = DBConnector.getConnection();
            Statement st = con.createStatement();
            
    		String s1 = null, s2 = null;
    		ResultSet rez = st.executeQuery("select e.firstname,e.lastname from orderb o,invoiceb i,detailsb d,allproducts ap,supplier s,employee e\n" + 
    				"where d.obid = o.obid &&\n" + 
    				"	  d.barcode = ap.barcode &&\n" + 
    				"      i.obid = o.obid &&\n" + 
    				"      o.sid = s.sid &&\n" + 
    				"      o.eid = e.eid &&\n" + 
    				"      o.dayorder >= '" + datefromd + "' &&\n" + 
    				"      o.dayorder <= '" + datetod + "' &&\n" + 
    				"      i.price in (\n" + 
    				"      select max(price) from invoiceb);");
            while(rez.next()) {
            	s1 = rez.getString("firstname");
            	s2 = rez.getString("lastname");
            }
            maxordervaluebyLabel.setText(s1 + " " + s2);
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select count(e.eid) as eid from employee e\n" + 
    				"where e.exist = 1;");
            while(rez.next()) {
            	s1 = rez.getString("eid");
            }
            numofemployeeLabel.setText(s1);
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select count(p.barcode) as barcode from product p\n" + 
    				"where p.quantity > 0;");
            while(rez.next()) {
            	s1 = rez.getString("barcode");
            }
            availableproductsLabel.setText(s1);
            
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select count(s.sid) as sid from supplier s\n" + 
    				"where s.exist = 1 ;");
            while(rez.next()) {
            	s1 = rez.getString("sid");
            }
            numofsuppliersLabel.setText(s1);
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select sum(i.price) as price from invoiceb i,orderb o\n" + 
    				"where  i.obid = o.obid &&\n" + 
    				"	   o.dayorder >= '" + datefromd + "' &&\n" + 
    				"	   o.dayorder <= '" + datetod + "';");
            while(rez.next()) {
            	s1 = rez.getString("price");
            }
            productpurchasesLabel.setText(s1);
            freightcostLabel.setText("0");
            costofgoodssoldLabel.setText(s1);
            costofgoodsLabel.setText(s1);
            System.out.println(s1);
            
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select sum(i.price) as price from invoices i,orders o\n" + 
    				"where  i.osid = o.osid &&\n" + 
    				"	   o.dayorder >= '" + datefromd + "' &&\n" + 
    				"	   o.dayorder <= '" + datetod + "';");
            while(rez.next()) {
            	s1 = rez.getString("price");
            }
            productssalesLabel.setText(s1);
            int NI;
            NI = Integer.valueOf(productssalesLabel.getText()) - Integer.valueOf(costofgoodssoldLabel.getText());
            netincomeLabel.setText(String.valueOf(NI));
            System.out.println(NI);
            
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select count(o.osid) as osid from orders o\n" + 
    				"where  o.dayorder >= '" + datefromd + "' &&\n" + 
    				"	   o.dayorder <= '" + datetod + "';");
            while(rez.next()) {
            	s1 = rez.getString("osid");
            }
            numofordersLabel.setText(s1);
            
            
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select sum(d.quantitysoled) as sum from orders o,detailss d\n" + 
    				"where o.osid = d.osid &&\n" + 
    				"	  o.dayorder >= '" + datefromd + "' &&\n" + 
    				"      o.dayorder <= '" + datetod + "';");
            while(rez.next()) {
            	s1 = rez.getString("sum");
            }
            itemssoldLabel.setText(s1);
            System.out.println(s1);
            
            
            s1 = null;
            s2 = null;
    		rez = st.executeQuery("select count(c.cid) as count from customer c\n" + 
    				"where c.exist = 1 ;");
            while(rez.next()) {
            	s1 = rez.getString("count");
            }
            numofcustomersLabel.setText(s1);
            System.out.println(s1);
            
            
            int t1 = Integer.valueOf(productssalesLabel.getText());
            int t2 = Integer.valueOf(numofordersLabel.getText());
            int t3 = t1/t2;
            String t4 = String.valueOf(t3);
            avgordervalueLabel.setText(t4);
            
            freightcostLabel.setText("0");
            
    	}catch(Exception e){
    		System.out.println(e);
    	}
    }
    
    @FXML
    void backOnAct(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("HR Page");
        stage.show();
        backBTN.getScene().getWindow().hide();
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}

}
