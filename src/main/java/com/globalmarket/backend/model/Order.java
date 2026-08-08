package com.globalmarket.backend.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name="orders")
public class Order {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String customerName;


    private String customerEmail;


    private String customerPhone;


    private double totalPrice;

private String status = "PENDING";

    @Temporal(TemporalType.TIMESTAMP)
    private Date orderDate = new Date();
    @JsonIgnore
@OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        orphanRemoval = true
)
private List<OrderItem> items = new ArrayList<>();


    public Long getId(){
        return id;
    }


    public String getCustomerName(){
        return customerName;
    }


    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }


    public String getCustomerEmail(){
        return customerEmail;
    }


    public void setCustomerEmail(String customerEmail){
        this.customerEmail = customerEmail;
    }


    public String getCustomerPhone(){
        return customerPhone;
    }


    public void setCustomerPhone(String customerPhone){
        this.customerPhone = customerPhone;
    }


    public double getTotalPrice(){
        return totalPrice;
    }


    public void setTotalPrice(double totalPrice){
        this.totalPrice = totalPrice;
    }


    public Date getOrderDate(){
        return orderDate;
    }


    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }

public String getStatus(){

    return status;

}


public void setStatus(String status){

    this.status = status;

}
public List<OrderItem> getItems(){

    return items;

}


public void setItems(List<OrderItem> items){

    this.items = items;

}
}