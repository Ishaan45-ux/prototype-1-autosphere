package com.autosphere.showroom.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicle_orders")
public class VehicleOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_number", nullable = false, unique = true)
    private String orderNumber;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "customer_email", nullable = false)
    private String customerEmail;

    @Column(name = "base_model_name", nullable = false)
    private String baseModelName;

    @Column(name = "chassis_type", nullable = false)
    private String chassisType; // GT_COUPE, SUV, SEDAN

    @Column(name = "base_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal basePrice;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "order_selected_modifications",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "modification_id")
    )
    private Set<ModificationOption> selectedModifications = new HashSet<>();

    @Column(name = "total_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Column(name = "booking_deposit_paid", nullable = false, precision = 12, scale = 2)
    private BigDecimal bookingDepositPaid;

    @Column(name = "delivery_dues_remaining", nullable = false, precision = 12, scale = 2)
    private BigDecimal deliveryDuesRemaining;

    @Column(name = "order_status", nullable = false)
    private String orderStatus;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "payment_transaction_id")
    private String paymentTransactionId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public VehicleOrder() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.orderStatus == null) {
            this.orderStatus = "CONFIRMED_DEPOSIT_PAID";
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public String getBaseModelName() { return baseModelName; }
    public void setBaseModelName(String baseModelName) { this.baseModelName = baseModelName; }

    public String getChassisType() { return chassisType; }
    public void setChassisType(String chassisType) { this.chassisType = chassisType; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }

    public Set<ModificationOption> getSelectedModifications() { return selectedModifications; }
    public void setSelectedModifications(Set<ModificationOption> selectedModifications) {
        this.selectedModifications = selectedModifications;
    }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public BigDecimal getBookingDepositPaid() { return bookingDepositPaid; }
    public void setBookingDepositPaid(BigDecimal bookingDepositPaid) { this.bookingDepositPaid = bookingDepositPaid; }

    public BigDecimal getDeliveryDuesRemaining() { return deliveryDuesRemaining; }
    public void setDeliveryDuesRemaining(BigDecimal deliveryDuesRemaining) {
        this.deliveryDuesRemaining = deliveryDuesRemaining;
    }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentTransactionId() { return paymentTransactionId; }
    public void setPaymentTransactionId(String paymentTransactionId) { this.paymentTransactionId = paymentTransactionId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}