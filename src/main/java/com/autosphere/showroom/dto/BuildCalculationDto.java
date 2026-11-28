package com.autosphere.showroom.dto;

import com.autosphere.showroom.entity.ModificationOption;
import java.math.BigDecimal;
import java.util.List;

public class BuildCalculationDto {

    private BigDecimal basePrice;
    private BigDecimal modificationsTotal;
    private BigDecimal totalPrice;
    private BigDecimal bookingDeposit;
    private BigDecimal deliveryDues;
    private List<ModificationOption> selectedOptions;

    public BuildCalculationDto() {
    }

    public BuildCalculationDto(BigDecimal basePrice, BigDecimal modificationsTotal, BigDecimal totalPrice,
                               BigDecimal bookingDeposit, BigDecimal deliveryDues,
                               List<ModificationOption> selectedOptions) {
        this.basePrice = basePrice;
        this.modificationsTotal = modificationsTotal;
        this.totalPrice = totalPrice;
        this.bookingDeposit = bookingDeposit;
        this.deliveryDues = deliveryDues;
        this.selectedOptions = selectedOptions;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public BigDecimal getModificationsTotal() {
        return modificationsTotal;
    }

    public void setModificationsTotal(BigDecimal modificationsTotal) {
        this.modificationsTotal = modificationsTotal;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getBookingDeposit() {
        return bookingDeposit;
    }

    public void setBookingDeposit(BigDecimal bookingDeposit) {
        this.bookingDeposit = bookingDeposit;
    }

    public BigDecimal getDeliveryDues() {
        return deliveryDues;
    }

    public void setDeliveryDues(BigDecimal deliveryDues) {
        this.deliveryDues = deliveryDues;
    }

    public List<ModificationOption> getSelectedOptions() {
        return selectedOptions;
    }

    public void setSelectedOptions(List<ModificationOption> selectedOptions) {
        this.selectedOptions = selectedOptions;
    }
}
