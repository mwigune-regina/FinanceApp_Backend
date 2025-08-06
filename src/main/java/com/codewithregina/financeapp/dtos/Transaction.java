package com.codewithregina.financeapp.dtos;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;


@Entity
public class Transaction {
    @Id @GeneratedValue
    private Long id;
    private String title;
    private String desc;
    private Double amount;
    private String date;

    public Transaction() {}
    public Transaction(Long id, String title, String desc, Double amount, String date) {
        this.id = id;
        this.title = title;
        this.desc = desc;
        this.amount = amount;
        this.date = date;
    }


    // getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Double getAmount() {
        return amount;
    }

    public String getDesc() {
        return desc;
    }

    public String getDate() {
        return date;
    }

    //SETTERS
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}


