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
public class Supplier {
    SimpleIntegerProperty supid,phone;
    SimpleStringProperty firstname,lastname;

    public Supplier(Integer supid, Integer phone, String firstname, String lastname) {
        this.supid = new SimpleIntegerProperty(supid);
        this.phone = new SimpleIntegerProperty(phone);
        this.firstname =new SimpleStringProperty( firstname);
        this.lastname = new SimpleStringProperty(lastname);
    }

    public Integer getSupid() {
        return supid.get();
    }

    public Integer getPhone() {
        return phone.get();
    }

    public String getFirstname() {
        return firstname.get();
    }

    public String getLastname() {
        return lastname.get();
    }

    public void setSupid(SimpleIntegerProperty supid) {
        this.supid = supid;
    }

    public void setPhone(SimpleIntegerProperty phone) {
        this.phone = phone;
    }

    public void setFirstname(SimpleStringProperty firstname) {
        this.firstname = firstname;
    }

    public void setLastname(SimpleStringProperty lastname) {
        this.lastname = lastname;
    }
}
