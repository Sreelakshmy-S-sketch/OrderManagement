package com.example.orderapp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.json.bind.annotation.JsonbTypeAdapter;
import com.example.orderapp.json.LocalDateTimeAdapter;

public class Order {

    private int id;
    private String productName;
    private int quantity;
    private BigDecimal price;

@JsonbTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime createdAt;

    public Order() {}

    // getters and setters ONLY
    // :x: no custom toString() for REST output

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
// package com.example.orderapp.model;

// import java.io.Serializable;
// import java.math.BigDecimal;
// import java.time.LocalDateTime;

// public class Order implements Serializable {
//     private int id;
//     private String productName;
//     private int quantity;
//     private BigDecimal price;
//     private LocalDateTime createdAt;

//     public Order() { }

//     public Order(String productName, int quantity, BigDecimal price) {
//         this.productName = productName;
//         this.quantity = quantity;
//         this.price = price;
//     }

//     public int getId() { return id; }
//     public void setId(int id) { this.id = id; }

//     public String getProductName() { return productName; }
//     public void setProductName(String productName) { this.productName = productName; }

//     public int getQuantity() { return quantity; }
//     public void setQuantity(int quantity) { this.quantity = quantity; }

//     public BigDecimal getPrice() { return price; }
//     public void setPrice(BigDecimal price) { this.price = price; }

//     public LocalDateTime getCreatedAt() { return createdAt; }
//     public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
// }
