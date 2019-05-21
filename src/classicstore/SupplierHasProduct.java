/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 */
public class SupplierHasProduct {
    SimpleIntegerProperty SupplierID;
    SimpleStringProperty firstname;
    SimpleStringProperty lastname;
    SimpleIntegerProperty price;
    SimpleIntegerProperty phone;

    public void setPhone(Integer phone) {
        this.phone = new SimpleIntegerProperty( phone);
    }

    public Integer getPhone() {
        return phone.get();
    }

    public void setSupplierID(Integer SupplierID) {
        this.SupplierID =new SimpleIntegerProperty( SupplierID);
    }

    public void setFirstname(String firstname) {
        this.firstname = new SimpleStringProperty(firstname);
    }

    public void setLastname(String lastname) {
        this.lastname = new SimpleStringProperty(lastname);
    }

    public void setPrice(Integer price) {
        this.price = new SimpleIntegerProperty(price);
    }

    public Integer getSupplierID() {
        return SupplierID.get();
    }

    public String getFirstname() {
        return firstname.get();
    }

    public String getLastname() {
        return lastname.get();
    }

    public Integer getPrice() {
        return price.get();
    }

    public SupplierHasProduct(Integer SupplierID, String firstname, String lastname, Integer price,Integer phone) {
        this.SupplierID = new SimpleIntegerProperty(SupplierID);
        this.firstname = new SimpleStringProperty(firstname);
        this.lastname = new SimpleStringProperty(lastname);
        this.price = new SimpleIntegerProperty(price);
        this.phone=new SimpleIntegerProperty(phone);
    }
    
}
