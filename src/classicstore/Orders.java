package classicstore;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Orders {
    SimpleStringProperty dayorder;
    SimpleIntegerProperty osid,eid,cid,totalprice;

    public Orders(Integer osid, String dayorder, Integer eid, Integer cid, Integer totalprice) {
        this.dayorder = new SimpleStringProperty(dayorder);
        this.osid =  new SimpleIntegerProperty(osid);
        this.eid = new SimpleIntegerProperty(eid);
        this.cid = new SimpleIntegerProperty(cid);
        this.totalprice = new SimpleIntegerProperty(totalprice);
    }



    public Orders() {
    }

    public String getDayorder() {
        return dayorder.get();
    }

    public Integer getOsid() {
        return osid.get();
    }

    public Integer getEid() {
        return eid.get();
    }

    public Integer getCid() {
        return cid.get();
    }
    
    public Integer getTotalprice() {
        return totalprice.get();
    }

    public void setDayorder(String dayorder) {
        this.dayorder =new SimpleStringProperty(dayorder);
    }

    public void setOsid(Integer osid) {
        this.osid = new SimpleIntegerProperty(osid);
    }

    public void setEid(Integer eid) {
        this.eid = new SimpleIntegerProperty(eid);
    }

    public void setCid(Integer cid) {
        this.cid =new SimpleIntegerProperty(cid);
    }
    
    public void setTotalprice(Integer totalprice) {
        this.totalprice =new SimpleIntegerProperty(totalprice);
    }
    

}