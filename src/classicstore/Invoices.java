package classicstore;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Invoices {
	SimpleStringProperty brand,typeofproduct,size;
    SimpleIntegerProperty productbarcode,unitprice,quantity,total;

    public Invoices(Integer productbarcode, String brand, String typeofproduct, String size, Integer unitprice, Integer quantity, Integer total) {
    	this.productbarcode = new SimpleIntegerProperty(productbarcode);
        this.brand = new SimpleStringProperty(brand);
        this.typeofproduct = new SimpleStringProperty(typeofproduct);
        this.size = new SimpleStringProperty(size);
        this.unitprice =  new SimpleIntegerProperty(unitprice);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.total = new SimpleIntegerProperty(total);
    }



    public Invoices() {
    }
    
    public Integer getProductbarcode() {
        return productbarcode.get();
    }
    
    public String getBrand() {
        return brand.get();
    }
    
    public String getTypeofproduct() {
        return typeofproduct.get();
    }
    
    public String getSize() {
        return size.get();
    }
    
    public Integer getUnitprice() {
        return unitprice.get();
    }

    public Integer getQuantity() {
        return quantity.get();
    }

    public Integer getTotal() {
        return total.get();
    }

    public void setProductbarcode(Integer productbarcode) {
        this.productbarcode = new SimpleIntegerProperty(productbarcode);
    }
    
    public void setBrand(String brand) {
        this.brand =new SimpleStringProperty(brand);
    }

    public void setTypeofproduct(String typeofproduct) {
        this.typeofproduct =new SimpleStringProperty(typeofproduct);
    }

    public void setSize(String size) {
        this.size =new SimpleStringProperty(size);
    }
    
    public void setUnitprice(Integer unitprice) {
        this.unitprice = new SimpleIntegerProperty(unitprice);
    }

    public void setQuantity(Integer quantity) {
        this.quantity = new SimpleIntegerProperty(quantity);
    }

    public void setTotal(Integer total) {
        this.total =new SimpleIntegerProperty(total);
    }
    
}
