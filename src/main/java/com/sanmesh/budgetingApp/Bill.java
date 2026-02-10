package com.sanmesh.budgetingApp;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String billName;
    private Double price;
    private String category;
    private LocalDate date;

    public Bill() {}

    public Bill(String username, String billName, Double price, String category, LocalDate date) {
        this.username = username;
        this.billName = billName;
        this.price = price;
        this.category = category;
        this.date = date;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getBillName() { return billName; }
    public void setBillName(String billName) { this.billName = billName; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
