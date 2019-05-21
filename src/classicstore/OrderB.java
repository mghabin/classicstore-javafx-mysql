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
public class OrderB {
    SimpleIntegerProperty orderID,employeeID,supplierID,ivoice;
    SimpleStringProperty date;

    public OrderB(Integer orderID, Integer employeeID, Integer supplierID, Integer ivoice, String date) {
        this.orderID = new SimpleIntegerProperty(orderID);
        this.employeeID = new SimpleIntegerProperty(employeeID);
        this.supplierID = new SimpleIntegerProperty(supplierID);
        this.ivoice = new SimpleIntegerProperty(ivoice);
        this.date = new SimpleStringProperty(date);
    }

    public void setOrderID(Integer orderID) {
        this.orderID = new SimpleIntegerProperty(orderID);
    }

    public void setEmployeeID(Integer employeeID) {
        this.employeeID = new SimpleIntegerProperty(employeeID);
    }

    public void setSupplierID(Integer supplierID) {
        this.supplierID = new SimpleIntegerProperty(supplierID);
    }

    public void setIvoice(Integer ivoice) {
        this.ivoice = new SimpleIntegerProperty(ivoice);
    }

    public void setDate(String date) {
        this.date = new SimpleStringProperty(date);
    }

    public Integer getOrderID() {
        return orderID.get();
    }

    public Integer getEmployeeID() {
        return employeeID.get();
    }

    public Integer getSupplierID() {
        return supplierID.get();
    }

    public Integer getIvoice() {
        return ivoice.get();
    }

    public String getDate() {
        return date.get();
    }
    
}
