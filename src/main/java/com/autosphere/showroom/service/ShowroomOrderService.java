package com.autosphere.showroom.service;

import com.autosphere.showroom.dto.BuildCalculationDto;
import com.autosphere.showroom.dto.OrderRequestDto;
import com.autosphere.showroom.entity.ModificationOption;
import com.autosphere.showroom.entity.VehicleOrder;
import com.autosphere.showroom.repository.ModificationOptionRepository;
import com.autosphere.showroom.repository.VehicleOrderRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShowroomOrderService {

    private static final BigDecimal DEPOSIT_RATE = new BigDecimal("0.10");

    private final ModificationOptionRepository modificationOptionRepository;
    private final VehicleOrderRepository vehicleOrderRepository;
    private final CompatibilityRulesEngine compatibilityRulesEngine;

    public ShowroomOrderService(ModificationOptionRepository modificationOptionRepository,
                                VehicleOrderRepository vehicleOrderRepository,
                                CompatibilityRulesEngine compatibilityRulesEngine) {
        this.modificationOptionRepository = modificationOptionRepository;
        this.vehicleOrderRepository = vehicleOrderRepository;
        this.compatibilityRulesEngine = compatibilityRulesEngine;
    }

    public BuildCalculationDto previewBuild(String chassisType, BigDecimal basePrice, List<Long> modificationIds) {
        List<ModificationOption> selectedOptions = (modificationIds == null || modificationIds.isEmpty())
                ? Collections.emptyList()
                : modificationOptionRepository.findAllById(modificationIds);

        compatibilityRulesEngine.validateSelection(chassisType, selectedOptions);

        BigDecimal normalizedBasePrice = (basePrice != null ? basePrice : BigDecimal.ZERO)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal modificationsTotal = selectedOptions.stream()
                .map(ModificationOption::getPrice)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalPrice = normalizedBasePrice.add(modificationsTotal)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal bookingDeposit = totalPrice.multiply(DEPOSIT_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal deliveryDues = totalPrice.subtract(bookingDeposit)
                .setScale(2, RoundingMode.HALF_UP);

        return new BuildCalculationDto(
                normalizedBasePrice,
                modificationsTotal,
                totalPrice,
                bookingDeposit,
                deliveryDues,
                selectedOptions
        );
    }

    @Transactional
    public VehicleOrder placeOrder(OrderRequestDto request) {
        BuildCalculationDto calculation = previewBuild(
                request.getChassisType(),
                request.getBasePrice(),
                request.getModificationIds()
        );

        VehicleOrder order = new VehicleOrder();
        order.setOrderNumber(String.format("AS-%06d", Math.abs(System.currentTimeMillis() % 1000000)));
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setBaseModelName(request.getBaseModelName());
        order.setChassisType(request.getChassisType());
        order.setBasePrice(calculation.getBasePrice());
        order.setSelectedModifications(new HashSet<>(calculation.getSelectedOptions()));
        order.setTotalPrice(calculation.getTotalPrice());
        order.setBookingDepositPaid(calculation.getBookingDeposit());
        order.setDeliveryDuesRemaining(calculation.getDeliveryDues());
        order.setOrderStatus("CONFIRMED_DEPOSIT_PAID");
        order.setPaymentMethod(request.getPaymentMethod());
        order.setPaymentTransactionId(request.getPaymentTransactionId());

        return vehicleOrderRepository.save(order);
    }
}
