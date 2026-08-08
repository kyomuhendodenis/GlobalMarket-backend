package com.globalmarket.backend.dto;

public class DashboardStats {

    private long products;
    private long orders;
    private double sales;

    public DashboardStats() {
    }

    public DashboardStats(long products, long orders, double sales) {
        this.products = products;
        this.orders = orders;
        this.sales = sales;
    }

    public long getProducts() {
        return products;
    }

    public void setProducts(long products) {
        this.products = products;
    }

    public long getOrders() {
        return orders;
    }

    public void setOrders(long orders) {
        this.orders = orders;
    }

    public double getSales() {
        return sales;
    }

    public void setSales(double sales) {
        this.sales = sales;
    }
}