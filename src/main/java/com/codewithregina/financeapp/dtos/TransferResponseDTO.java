package com.codewithregina.financeapp.dtos;


import java.math.BigDecimal;
import java.util.UUID;

public class TransferResponseDTO {

    private UUID id;
    private BigDecimal amount;
    private String merchant;
    private String description;
    private String type;
//    private Integer receiverNumber;
//    private String receiverName;
//    private Integer senderNumber;

    // Getters and setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

     public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

//    public Integer getReceiverNumber() {
//        return receiverNumber;
//    }
//
//    public void setReceiverNumber(Integer receiverNumber) {
//        this.receiverNumber = receiverNumber;
//    }
//
//    public String getReceiverName() {
//        return receiverName;
//    }
//
//    public void setReceiverName(String receiverName) {
//        this.receiverName = receiverName;
//    }
//
//    public Integer getSenderNumber() {
//        return senderNumber;
//    }
//
//    public void setSenderNumber(Integer senderNumber) {
//        this.senderNumber = senderNumber;
//    }
}

