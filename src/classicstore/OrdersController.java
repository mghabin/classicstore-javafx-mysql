/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

//import com.sun.deploy.util.SystemUtils;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;
import java.util.function.Predicate;

//import com.mysql.cj.x.protobuf.MysqlxCrud.Order;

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
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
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
 * @author T
 */
public class OrdersController implements Initializable {

	@FXML
	private Button backBTN;

	@FXML
	private Button showOrdersBTN;

	@FXML
	private Button makeOrderBTN;

	@FXML
	private Button moveToOrder;

	@FXML
	private Button showcustomersBTN;

	@FXML
	private TextField quantityTxt;

	@FXML
	private TextField cidTxt;

	@FXML
	private TextField searchTX;

	@FXML
	private Button moveToProducts;

	@FXML
	private DatePicker dateTxt;
	@FXML
	private CheckBox sizeCB;
	@FXML
	private CheckBox barcodeCB;
	@FXML
	private CheckBox brandCB;
	@FXML
	private CheckBox priceCB;

	@FXML
	private TableView<Product> tableAll;

	@FXML
	private TableColumn<Product, String> productBrand;

	@FXML
	private TableColumn<Product, String> productSize;

	@FXML
	private TableColumn<Product, Integer> productPrice;

	@FXML
	private TableColumn<Product, Integer> productBarcode;

	@FXML
	private TableColumn<Product, Integer> productQuantity;

	@FXML
	private TableView<Product> tableSelected;

	@FXML
	private TableColumn<Product, String> OProductBrand;

	@FXML
	private TableColumn<Product, String> OProductSize;

	@FXML
	private TableColumn<Product, Integer> OProductPrice;

	@FXML
	private TableColumn<Product, Integer> OProductBarcode;

	@FXML
	private TableColumn<Product, Integer> OProductQuantity;

	ObservableList<Product> ob = FXCollections.observableArrayList();
	ObservableList<Product> ob1 = FXCollections.observableArrayList();

	@FXML
	void moveToTable(ActionEvent event) throws SQLException {
		Product p = tableAll.getSelectionModel().getSelectedItem();

		int i = (Integer.parseInt(quantityTxt.getText()));

		if (i > 0) {
			if (p.getQuantity() - i >= 0) {

				Connection con = DBConnector.getConnection();
				con.prepareStatement("update product set quantity=" + String.valueOf(p.getQuantity() - i)
						+ " where barcode=" + String.valueOf(p.getBarcode()) + ";").executeUpdate();
				p.setQuantity(i);
				con.close();

				int u;
				int f;
				for (int j = 0; j < ob1.size(); j++) {
					if (p.getBarcode().equals(ob1.get(j).getBarcode())) {
						u = ob1.get(j).getQuantity();
						f = p.getQuantity();
						System.out.println(f + u);
						p.setQuantity(f + u);
						ob1.remove(ob1.get(j));
					}
				}

				ob1.add(p);
				makeRF1();
				makeRF();
			} else {
				Alert a = new Alert(Alert.AlertType.ERROR);
				a.setTitle("cant move the product");
				a.setContentText("there is no enough quantity");
				a.show();
			}
		} else {
			Alert b = new Alert(Alert.AlertType.ERROR);
			b.setTitle("cant move the product");
			b.setContentText("the quantity can't be negative or zero value!!");
			b.show();
		}

	}

	@FXML
	void moveBack(ActionEvent event) throws SQLException {
		Product p = tableSelected.getSelectionModel().getSelectedItem();
		int i = (Integer.parseInt(quantityTxt.getText()));
		int k = 0;

		if (i > 0) {
			if (p.getQuantity() - i >= 0) {
				Connection con = DBConnector.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(
						"select p.quantity from product p where p.barcode =" + String.valueOf(p.getBarcode()) + ";");

				while (rs.next()) {
					k = Integer.valueOf(rs.getString("p.quantity"));
				}

				con.prepareStatement("update product set quantity=" + String.valueOf(k + i) + " where barcode="
						+ String.valueOf(p.getBarcode()) + ";").executeUpdate();
				con.close();

				int m = p.getQuantity();
				tableSelected.getSelectionModel().getSelectedItem().setQuantity(m - i);
				p.setQuantity(m - i);

				if (tableSelected.getSelectionModel().getSelectedItem().getQuantity() == 0) {
					ObservableList<Product> singleProduct;
					singleProduct = tableSelected.getSelectionModel().getSelectedItems();
					singleProduct.forEach(ob1::remove);

				}

				makeRF1();
				makeRF();
			} else {
				Alert a = new Alert(Alert.AlertType.ERROR);
				a.setTitle("cant move the product");
				a.setContentText("there is no enough quantity");
				a.show();
			}
		} else {
			Alert b = new Alert(Alert.AlertType.ERROR);
			b.setTitle("cant move the product");
			b.setContentText("the quantity can't be negative or zero value!!");
			b.show();
		}
	}

	@FXML
	void back(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.show();
		stage.setTitle("Home Page");
		backBTN.getScene().getWindow().hide();
	}

	@FXML
	void makeOrder(ActionEvent event) {

		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Selection");
		alert.setHeaderText("Choose type of customer:");

		ButtonType existingcustomer = new ButtonType("Existing Customer");
		ButtonType pilotcustomer = new ButtonType("Pilot Customer");

		// Remove default ButtonTypes
		alert.getButtonTypes().clear();

		alert.getButtonTypes().addAll(existingcustomer, pilotcustomer);

		// option != null.
		Optional<ButtonType> option = alert.showAndWait();

		if (option.get() == existingcustomer) {

			if ((dateTxt.getValue() != null) && (cidTxt.getText() != null)) {
				try {
					Connection con = DBConnector.getConnection();
					Statement st = con.createStatement();
					String o = null;
					int osid = 1;
					ResultSet rs = st.executeQuery("select max(osid) as mx from orders");
					while (rs.next()) {
						o = rs.getString("mx");
					}
					if (o != null) {
						osid = Integer.valueOf(o);
						osid += 1;
					}

					int ex = 2;
					int cid = Integer.valueOf(cidTxt.getText());
					rs = st.executeQuery("select exist from customer where cid = " + cid + ";");
					o = null;
					while (rs.next()) {
						o = rs.getString("exist");
					}
					if (o != null) {
						ex = Integer.valueOf(o);
					}
					if (ex == 1) {
//						rs = st.executeQuery("select * from customer where cid = " + cid + ";");
//						o = null;
//						String firstname = null,lastname = null,address = null,rank = null;
//						while (rs.next()) {
//							firstname = rs.getString("firstname");
//							lastname = rs.getString("lastname");
//							address = rs.getString("address");
//							rank = rs.getString("crank");
//						}
						
						
						

						LocalDate datee = dateTxt.getValue();
						// String date1 = "1-1-2010";
						con.prepareStatement("insert into orders values(" + osid + ", '" + datee + "', "
								+ LogInController.employeeID + ", " + cid + ");").executeUpdate();

						rs = st.executeQuery("select max(isid) as mx from invoices");
						o = null;
						int isid = 1;
						while (rs.next()) {
							o = rs.getString("mx");
						}
						if (o != null) {
							isid = Integer.valueOf(o);
							isid += 1;
						}

						int p = 0;
						for (int i = 0; i < ob1.size(); i++) {
							p += ob1.get(i).getQuantity() * ob1.get(i).getPrice();
						}

						con.prepareStatement(
								"insert into invoices values(" + isid + ", '" + datee + "', " + osid + ", " + p + ");")
								.executeUpdate();

						for (int i = 0; i < ob1.size(); i++) {
							ResultSet rs3 = st.executeQuery("select max(did) as mx from detailss");
							String d = null;
							int did = 1;
							while (rs3.next()) {
								d = rs3.getString("mx");
							}
							if (d != null) {
								did = Integer.valueOf(d);
								did += 1;
							}

							con.prepareStatement("insert into detailss values(" + did + ", " + osid + ", "
									+ ob1.get(i).getBarcode() + ", " + ob1.get(i).getQuantity() + ");").executeUpdate();
						}
						con.close();
						ob1.clear();
						// Orders o1 = new Orders ("",o,LogInController.empid,c);
						Alert a = new Alert(Alert.AlertType.INFORMATION);
						a.setContentText("Order has been made successfully");
						a.setTitle("Done");
						a.show();
					}
					else {
						Alert a = new Alert(Alert.AlertType.ERROR);
						a.setContentText("The customer does not exist or may be deleted");
						a.setTitle("ERROR");
						a.show();
					}

				} catch (Exception ex) {
					System.out.println(ex);
				}
			} else {
				Alert a = new Alert(Alert.AlertType.ERROR);
				a.setContentText("FILL THE DATE");
				a.setTitle("YOU HAVA TO FILL THE DATE");
				a.show();
			}

		} else if (option.get() == pilotcustomer) {

			if (dateTxt.getValue() != null) {
				try {
					Connection con = DBConnector.getConnection();
					Statement st = con.createStatement();
					String o = null;
					int osid = 1;
					ResultSet rs = st.executeQuery("select max(osid) as mx from orders");
					while (rs.next()) {
						o = rs.getString("mx");
					}
					if (o != null) {
						osid = Integer.valueOf(o);
						osid += 1;
					}

					rs = st.executeQuery("select max(cid) as mx from customer");
					o = null;
					int cid = 1;
					while (rs.next()) {
						o = rs.getString("mx");
					}
					if (o != null) {
						cid = Integer.valueOf(o);
						cid += 1;
					}

					con.prepareStatement("insert into customer values(" + cid + ", '-', '-', '-', '-'" + ",2);")
							.executeUpdate();

					LocalDate datee = dateTxt.getValue();
					// String date1 = "1-1-2010";
					con.prepareStatement("insert into orders values(" + osid + ", '" + datee + "', "
							+ LogInController.employeeID + ", " + cid + ");").executeUpdate();

					rs = st.executeQuery("select max(isid) as mx from invoices");
					o = null;
					int isid = 1;
					while (rs.next()) {
						o = rs.getString("mx");
					}
					if (o != null) {
						isid = Integer.valueOf(o);
						isid += 1;
					}

					int p = 0;
					for (int i = 0; i < ob1.size(); i++) {
						p += ob1.get(i).getQuantity() * ob1.get(i).getPrice();
					}

					con.prepareStatement(
							"insert into invoices values(" + isid + ", '" + datee + "', " + osid + ", " + p + ");")
							.executeUpdate();

					for (int i = 0; i < ob1.size(); i++) {
						ResultSet rs3 = st.executeQuery("select max(did) as mx from detailss");
						String d = null;
						int did = 1;
						while (rs3.next()) {
							d = rs3.getString("mx");
						}
						if (d != null) {
							did = Integer.valueOf(d);
							did += 1;
						}

						con.prepareStatement("insert into detailss values(" + did + ", " + osid + ", "
								+ ob1.get(i).getBarcode() + ", " + ob1.get(i).getQuantity() + ");").executeUpdate();
					}
					con.close();
					ob1.clear();
					// Orders o1 = new Orders ("",o,LogInController.empid,c);
					Alert a = new Alert(Alert.AlertType.INFORMATION);
					a.setContentText("Order has been made successfully");
					a.setTitle("Done");
					a.show();

				} catch (Exception ex) {
					System.out.println(ex);
				}
			} else {
				Alert a = new Alert(Alert.AlertType.ERROR);
				a.setContentText("FILL THE DATE");
				a.setTitle("YOU HAVA TO FILL THE DATE");
				a.show();
			}

		} else {
			Alert a = new Alert(Alert.AlertType.ERROR);
			a.setTitle("You don't choose customer type to sell him");
			a.setContentText("can't make order because you don't respond to choose type of customer");
			a.show();
		}

		cidTxt.setText("");
	}

	@FXML
	void showOrders(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("ShowOrders.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.setTitle("ALL ORDERS");
		stage.show();
		showOrdersBTN.getScene().getWindow().hide();
	}

	@FXML
	void showcustomersOnAct(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("Customer.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.setTitle("Customers Page");
		stage.show();
		showcustomersBTN.getScene().getWindow().hide();
	}

	@FXML
	void SearchTXonrel(KeyEvent event) {
		FilteredList<Product> filterData = new FilteredList<>(ob, p -> true);
		searchTX.textProperty().addListener((obsevable, oldvalue, newvalue) -> {
			filterData.setPredicate(pers -> {

				if (newvalue == null || newvalue.isEmpty()) {
					return true;
				}
				String typedText = newvalue.toLowerCase();
				if (String.valueOf(pers.getBarcode()).toLowerCase().indexOf(typedText) != -1
						&& barcodeCB.isSelected()) {

					return true;
				}
				if (pers.getBrand().toLowerCase().indexOf(typedText) != -1 && brandCB.isSelected()) {

					return true;
				}
				if (pers.getSize().toLowerCase().indexOf(typedText) != -1 && sizeCB.isSelected()) {

					return true;
				}
				if (String.valueOf(pers.getPrice()).toLowerCase().indexOf(typedText) != -1 && priceCB.isSelected()) {

					return true;
				}
				if (String.valueOf(pers.getQuantity()).toLowerCase().indexOf(typedText) != -1) {

					return true;
				}

				return false;
			});
			SortedList<Product> sortedList = new SortedList<>(filterData);
			sortedList.comparatorProperty().bind(tableAll.comparatorProperty());
			tableAll.setItems(sortedList);

		});
	}

	void makeRF() {
		ob.clear();
		quantityTxt.setText("1");
		try {
			Connection con = DBConnector.getConnection();
			Statement st = con.createStatement();
			ResultSet rez = st.executeQuery("select * from product where quantity > 0");
			while (rez.next()) {
				ob.add(new Product(rez.getString("size"), rez.getString("brand"), rez.getString("producttype"),
						Integer.valueOf(rez.getString("price")), Integer.valueOf(rez.getString("barcode")),
						Integer.valueOf(rez.getString("quantity"))));
			}

		} catch (Exception ex) {
			System.out.println(ex);
		}

		productBarcode.setCellValueFactory(new PropertyValueFactory<Product, Integer>("barcode"));
		productSize.setCellValueFactory(new PropertyValueFactory<Product, String>("size"));
		productBrand.setCellValueFactory(new PropertyValueFactory<Product, String>("brand"));
		productPrice.setCellValueFactory(new PropertyValueFactory<Product, Integer>("price"));
		productQuantity.setCellValueFactory(new PropertyValueFactory<Product, Integer>("quantity"));

		tableAll.setItems(FXCollections.observableArrayList());
		tableAll.setItems(ob);
	}

	void makeRF1() {
		ObservableList<Product> ob2 = FXCollections.observableArrayList();
		ob2.addAll(ob1);
		ob1.clear();
		ob1.addAll(ob2);

		OProductBarcode.setCellValueFactory(new PropertyValueFactory<Product, Integer>("barcode"));
		OProductSize.setCellValueFactory(new PropertyValueFactory<Product, String>("size"));
		OProductBrand.setCellValueFactory(new PropertyValueFactory<Product, String>("brand"));
		OProductPrice.setCellValueFactory(new PropertyValueFactory<Product, Integer>("price"));
		OProductQuantity.setCellValueFactory(new PropertyValueFactory<Product, Integer>("quantity"));

		tableSelected.setItems(FXCollections.observableArrayList());
		tableSelected.setItems(ob1);
	}

	@Override
	public void initialize(URL url, ResourceBundle rb) {

		makeRF();
	}

}
