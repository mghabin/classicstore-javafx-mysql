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
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class CustomerController implements Initializable {
	static Customer c;

	@FXML
	private TableView<Customer> tableCustomer;

	@FXML
	private TableColumn<Customer, Integer> cid;

	@FXML
	private TableColumn<Customer, String> firstname;

	@FXML
	private TableColumn<Customer, String> lastname;

	@FXML
	private TableColumn<Customer, String> address;

	@FXML
	private TableColumn<Customer, String> rank;

	@FXML
	private Button addBTN;

	@FXML
	private Button updateBTN;

	@FXML
	private Button deleteBTN;

	@FXML
	private Button backBTN;
	
	@FXML
	private Button backordersBTN;
	

	@FXML
	private TextField searchTX;

	ObservableList<Customer> ob = FXCollections.observableArrayList();

	@FXML
	void SearchTXonrel(KeyEvent event) {
		// personList is table setter getter
		FilteredList<Customer> filterData = new FilteredList<>(ob, p -> true);
		searchTX.textProperty().addListener((obsevable, oldvalue, newvalue) -> {
			filterData.setPredicate(pers -> {

				if (newvalue == null || newvalue.isEmpty()) {
					return true;
				}

				String typedText = newvalue.toLowerCase();

				if (String.valueOf(pers.getCid()).toLowerCase().indexOf(typedText) != -1) {

					return true;
				}
				if (String.valueOf(pers.getFirstname()).toLowerCase().indexOf(typedText) != -1) {

					return true;
				}

				if (String.valueOf(pers.getLastname()).toLowerCase().indexOf(typedText) != -1) {

					return true;
				}

				if (String.valueOf(pers.getAddress()).toLowerCase().indexOf(typedText) != -1) {

					return true;
				}

				if (String.valueOf(pers.getRank()).toLowerCase().indexOf(typedText) != -1) {

					return true;
				}

				return false;
			});
			SortedList<Customer> sortedList = new SortedList<>(filterData);
			sortedList.comparatorProperty().bind(tableCustomer.comparatorProperty());
			tableCustomer.setItems(sortedList);

		});
	}

	@FXML
	void addOnAct(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("addCustomer.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.setTitle("ADD CUSTOMER");
		stage.show();
		addBTN.getScene().getWindow().hide();
	}

	@FXML
	void backOnAct(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("HOME.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.setTitle("HOME PAGE");
		stage.show();
		backBTN.getScene().getWindow().hide();
	}
	
	@FXML
	void backordersOnAct(ActionEvent event) throws IOException {
		c = tableCustomer.getSelectionModel().getSelectedItem();
		Parent root = FXMLLoader.load(getClass().getResource("orders.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.setTitle("ORDERS PAGE");
		stage.show();
		backordersBTN.getScene().getWindow().hide();
	}

	@FXML
	void deleteOnAct(ActionEvent event) throws SQLException {
		Customer c = tableCustomer.getSelectionModel().getSelectedItem();
		int i = c.getCid();
		Connection con = DBConnector.getConnection();
		con.prepareStatement("update customer set exist = 2 where cid =" + i + ";").executeUpdate();
		tableCustomer.getItems().removeAll(tableCustomer.getSelectionModel().getSelectedItem());
		con.close();
		makeRF();

	}

	@FXML
	void updateOnAct(ActionEvent event) throws IOException {
		c = tableCustomer.getSelectionModel().getSelectedItem();
		Parent root = FXMLLoader.load(getClass().getResource("UpdateCustomer.fxml"));
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setScene(scene);
		stage.setTitle("UPDATE CUSTOMER PAGE");
		stage.show();
		updateBTN.getScene().getWindow().hide();
	}

	void makeRF() {
		ob.clear();
		try {
			Connection con = DBConnector.getConnection();
			Statement st = con.createStatement();
			ResultSet rez = st.executeQuery("select * from customer c where exist = 1");
			while (rez.next()) {
				ob.add(new Customer(Integer.valueOf(rez.getString("cid")), rez.getString("firstname"),
						rez.getString("lastname"), rez.getString("address"), rez.getString("crank")));
			}

		} catch (Exception ex) {
			System.out.println(ex);
		}

		cid.setCellValueFactory(new PropertyValueFactory<Customer, Integer>("cid"));
		firstname.setCellValueFactory(new PropertyValueFactory<Customer, String>("firstname"));
		lastname.setCellValueFactory(new PropertyValueFactory<Customer, String>("lastname"));
		address.setCellValueFactory(new PropertyValueFactory<Customer, String>("address"));
		rank.setCellValueFactory(new PropertyValueFactory<Customer, String>("rank"));

		tableCustomer.setItems(FXCollections.observableArrayList());
		tableCustomer.setItems(ob);
	}

	@Override
	public void initialize(URL url, ResourceBundle rb) {
		makeRF();
	}
}
