package persistence;

import java.util.Date;

public class ProductDTO {
    private String id;
    private String name;
    private int quantity;
    private double price;
    private String manufacturer;
    private Date receiveDate;
    private String supplier;
    private Date mfgDate;
    private String expDate;
    private int warrantyMonths;
    private String power;
    private String type;

    // Getter và Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public Date getReceiveDate() { return receiveDate; }
    public void setReceiveDate(Date receiveDate) { this.receiveDate = receiveDate; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public Date getMfgDate() { return mfgDate; }
    public void setMfgDate(Date mfgDate) { this.mfgDate = mfgDate; }

    public String getExpDate() { return expDate; }
    public void setExpDate(String expDate) { this.expDate = expDate; }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) { this.warrantyMonths = warrantyMonths; }

    public String getPower() { return power; }
    public void setPower(String power) { this.power = power; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
