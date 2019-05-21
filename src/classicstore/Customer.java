package classicstore;


import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Customer {
    SimpleStringProperty firstname,lastname,address,rank;
    SimpleIntegerProperty cid;

    public Customer(Integer cid, String firstname, String lastname, String address, String rank) {
        this.cid =  new SimpleIntegerProperty(cid);
        this.firstname = new SimpleStringProperty(firstname);
        this.lastname = new SimpleStringProperty(lastname);
        this.address = new SimpleStringProperty(address);
        this.rank = new SimpleStringProperty(rank);
    }



    public Customer() {
    }

    public Integer getCid() {
        return cid.get();
    }
    
    public String getFirstname() {
        return firstname.get();
    }

    public String getLastname() {
        return lastname.get();
    }

    public String getAddress() {
        return address.get();
    }
    
    public String getRank() {
        return rank.get();
    }

    

    public void setCid(Integer cid) {
        this.cid = new SimpleIntegerProperty(cid);
    }
    
    public void setFirstname(String firstname) {
        this.firstname =new SimpleStringProperty(firstname);
    }

    public void setLastname(String lastname) {
        this.lastname =new SimpleStringProperty(lastname);
    }

    public void setAddress(String address) {
        this.address =new SimpleStringProperty(address);
    }
    
    public void setRank(String rank) {
        this.rank =new SimpleStringProperty(rank);
    }
    

}