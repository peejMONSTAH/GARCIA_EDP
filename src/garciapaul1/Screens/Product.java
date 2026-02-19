package garciapaul1.Screens;

import java.io.Serializable;

public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private String productID;
    private String productName;
    private String category;
    private String description;
    private double costPrice;
    private double sellingPrice;
    private int quantity;
    private int reorderLevel;
    private String supplierName;
    private String unitOfMeasure;
    private String status;

    public Product(String productID, String productName, String category,
                   String description, double costPrice, double sellingPrice,
                   int quantity, int reorderLevel, String supplierName,
                   String unitOfMeasure, String status) {
        this.productID = productID;
        this.productName = productName;
        this.category = category;
        this.description = description;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.supplierName = supplierName;
        this.unitOfMeasure = unitOfMeasure;
        this.status = status;
    }

    // Getters
    public String getProductID() { return productID; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public double getCostPrice() { return costPrice; }
    public double getSellingPrice() { return sellingPrice; }
    public int getQuantity() { return quantity; }
    public int getReorderLevel() { return reorderLevel; }
    public String getSupplierName() { return supplierName; }
    public String getUnitOfMeasure() { return unitOfMeasure; }
    public String getStatus() { return status; }

    // Setters
    public void setProductID(String productID) { this.productID = productID; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setCategory(String category) { this.category = category; }
    public void setDescription(String description) { this.description = description; }
    public void setCostPrice(double costPrice) { this.costPrice = costPrice; }
    public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    public void setUnitOfMeasure(String unitOfMeasure) { this.unitOfMeasure = unitOfMeasure; }
    public void setStatus(String status) { this.status = status; }
}
