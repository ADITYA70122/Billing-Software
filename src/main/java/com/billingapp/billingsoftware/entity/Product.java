package com.billingapp.billingsoftware.entity;

public class Product {
    //Fields:
    //id
    //name
    //price
    //gstPercentage
    //stockQuantity
    private long productId;
    private String productName;
    private double productPrice;
    private double gstPercentage;
    private int stockQuantity;

    public Product(long productId, String productName, double productPrice,double gstPercentage ,int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.gstPercentage = gstPercentage;
        this.stockQuantity = stockQuantity;

    }

    public Product() {

    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public double getGstPercentage() {
        return gstPercentage;
    }

    public void setGstPercentage(double gstPercentage) {
        this.gstPercentage = gstPercentage;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
