/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.util.concurrent.Semaphore;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import sun.java2d.pipe.SpanShapeRenderer;

/**
 *
 */
public class Product {

    SimpleStringProperty size, brand, productType;
    SimpleIntegerProperty price, barcode, quantity;

    public Product() {
    }

    public Product(String size, String brand, String productType, Integer price, Integer barcode, Integer quantity) {
        this.size = new SimpleStringProperty(size);
        this.brand = new SimpleStringProperty(brand);
        this.productType = new SimpleStringProperty(productType);
        this.price = new SimpleIntegerProperty(price);
        this.barcode = new SimpleIntegerProperty(barcode);
        this.quantity = new SimpleIntegerProperty(quantity);
    }

    Product(String size, String brand, String productType, Integer barcode) {
        this.size = new SimpleStringProperty(size);
        this.brand = new SimpleStringProperty(brand);
        this.productType = new SimpleStringProperty(productType);
        this.barcode = new SimpleIntegerProperty(barcode);
    }

    public void setSize(String size) {
        this.size = new SimpleStringProperty(size);
    }

    public void setBrand(String brand) {
        this.brand = new SimpleStringProperty(brand);
    }

    public void setProductType(String productType) {
        this.productType = new SimpleStringProperty(productType);
    }

    public void setPrice(Integer price) {
        this.price = new SimpleIntegerProperty(price);
    }

    public void setBarcode(Integer barcode) {
        this.barcode = new SimpleIntegerProperty(barcode);
    }

    public void setQuantity(Integer quantity) {
        this.quantity = new SimpleIntegerProperty(quantity);
    }

    public String getSize() {
        return size.get();
    }

    public String getBrand() {
        return brand.get();
    }

    public String getProductType() {
        return productType.get();
    }

    public Integer getPrice() {
        return price.get();
    }

    public Integer getBarcode() {
        return barcode.get();
    }

    public Integer getQuantity() {
        return quantity.get();
    }

}
