package com.autosphere.showroom.dto;

import java.math.BigDecimal;
import java.util.List;

public class OrderRequestDto {

    private String customerName;
    private String customerEmail;
    private String baseModelName;
    private String chassisType;
    private BigDecimal basePrice;
    private List<Long> modificationIds;
    private String paymentMethod;
    private String paymentTransactionId;

    public OrderRequestDto() {
    }

    public OrderRequestDto(String customerName, String customerEmail, String baseModelName,
                           String chassisType, BigDecimal basePrice, List<Long> modificationIds) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.baseModelName = baseModelName;
        this.chassisType = chassisType;
        this.basePrice = basePrice;
        this.modificationIds = modificationIds;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getBaseModelName() {
        return baseModelName;
    }

    public void setBaseModelName(String baseModelName) {
        this.baseModelName = baseModelName;
    }

    public String getChassisType() {
        return chassisType;
    }

    public void setChassisType(String chassisType) {
        this.chassisType = chassisType;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public List<Long> getModificationIds() {
        return modificationIds;
    }

    public void setModificationIds(List<Long> modificationIds) {
        this.modificationIds = modificationIds;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentTransactionId() {
        return paymentTransactionId;
    }

    public void setPaymentTransactionId(String paymentTransactionId) {
        this.paymentTransactionId = paymentTransactionId;
    }
}
