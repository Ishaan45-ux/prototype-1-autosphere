package com.autosphere.showroom.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.autosphere.showroom.entity.ModificationOption;
import com.autosphere.showroom.entity.VehicleOrder;
import com.autosphere.showroom.repository.ModificationOptionRepository;
import com.autosphere.showroom.repository.VehicleOrderRepository;

@Component
public class ShowroomAiTools {

    private final ModificationOptionRepository modificationOptionRepository;
    private final VehicleOrderRepository vehicleOrderRepository;

    public ShowroomAiTools(ModificationOptionRepository modificationOptionRepository,
                           VehicleOrderRepository vehicleOrderRepository) {
        this.modificationOptionRepository = modificationOptionRepository;
        this.vehicleOrderRepository = vehicleOrderRepository;
    }

    @Tool(description = "Fetch compatible car accessories, paint finishes, wheels, or aero parts for a vehicle chassis code such as PORSCHE_911, LAMBORGHINI_HURACAN, or KOENIGSEGG_AGERA")
    public String getCompatibleModifications(@ToolParam(description = "Vehicle chassis code") String chassisType) {
        List<ModificationOption> parts = modificationOptionRepository.findAll().stream()
                .filter(opt -> "ALL".equalsIgnoreCase(opt.getCompatibleChassis())
                        || chassisType.equalsIgnoreCase(opt.getCompatibleChassis()))
                .toList();

        if (parts.isEmpty()) {
            return "No compatible modifications found for chassis: " + chassisType;
        }

        return parts.stream()
                .map(p -> String.format("%s [%s] - $%s (%s)",
                        p.getName(), p.getCategory(), p.getPrice(), p.getDescription()))
                .collect(Collectors.joining(" | "));
    }

    @Tool(description = "Look up a vehicle build order by its order number (e.g., AS-104829) to check total price, 10% booking deposit paid, 90% delivery dues remaining, and order status")
    public String checkOrderLedger(@ToolParam(description = "Order number starting with AS-") String orderNumber) {
        return vehicleOrderRepository.findAll().stream()
                .filter(o -> o.getOrderNumber() != null && o.getOrderNumber().equalsIgnoreCase(orderNumber.trim()))
                .findFirst()
                .map(this::formatOrderLedger)
                .orElse("Order " + orderNumber + " was not found in the showroom ledger.");
    }

    private String formatOrderLedger(VehicleOrder order) {
        return String.format(
                "Order %s | Vehicle: %s (%s) | Status: %s | Total Build: $%s | 10%% Booking Deposit Paid: $%s | 90%% Delivery Dues Remaining: $%s",
                order.getOrderNumber(),
                order.getBaseModelName(),
                order.getChassisType(),
                order.getOrderStatus(),
                order.getTotalPrice(),
                order.getBookingDepositPaid(),
                order.getDeliveryDuesRemaining()
        );
    }
}








































/*package com.autosphere.showroom.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.autosphere.showroom.dto.BuildCalculationDto;
import com.autosphere.showroom.entity.ModificationOption;
import com.autosphere.showroom.entity.VehicleOrder;
import com.autosphere.showroom.repository.ModificationOptionRepository;
import com.autosphere.showroom.repository.VehicleOrderRepository;

@Component
public class ShowroomAiTools {

    private final VehicleOrderRepository vehicleOrderRepository;
    private final ModificationOptionRepository modificationOptionRepository;
    private final ShowroomOrderService showroomOrderService;

    public ShowroomAiTools(VehicleOrderRepository vehicleOrderRepository,
                           ModificationOptionRepository modificationOptionRepository,
                           ShowroomOrderService showroomOrderService) {
        this.vehicleOrderRepository = vehicleOrderRepository;
        this.modificationOptionRepository = modificationOptionRepository;
        this.showroomOrderService = showroomOrderService;
    }

    @Tool(description = "Look up an existing vehicle order by order number (e.g., AS-123456) and return its customer, model, total price, 10% booking deposit paid, 90% delivery dues remaining, and status.")
    public String lookupOrderByNumber(String orderNumber) {
        if (orderNumber == null || orderNumber.isBlank()) {
            return "Please provide a valid order number (for example, AS-123456).";
        }

        Optional<VehicleOrder> optionalOrder = vehicleOrderRepository.findByOrderNumberIgnoreCase(orderNumber.trim());
        if (optionalOrder.isEmpty()) {
            return "No vehicle order found for order number: " + orderNumber.trim();
        }

        VehicleOrder order = optionalOrder.get();
        String modsSummary = (order.getSelectedModifications() == null || order.getSelectedModifications().isEmpty())
                ? "None"
                : order.getSelectedModifications().stream()
                        .map(mod -> mod.getName() + " ($" + mod.getPrice() + ")")
                        .collect(Collectors.joining(", "));

        return String.format(
                "Order %s | Customer: %s (%s) | Model: %s (%s) | Base Price: $%s | Total Price: $%s | 10%% Booking Deposit Paid: $%s | 90%% Delivery Dues Remaining: $%s | Status: %s | Modifications: %s",
                order.getOrderNumber(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getBaseModelName(),
                order.getChassisType(),
                order.getBasePrice(),
                order.getTotalPrice(),
                order.getBookingDepositPaid(),
                order.getDeliveryDuesRemaining(),
                order.getOrderStatus(),
                modsSummary
        );
    }

    @Tool(description = "List available vehicle modification parts and prices compatible with a given vehicle model code (PORSCHE_911, LAMBORGHINI_HURACAN, or KOENIGSEGG_AGERA).")
    public String getCompatiblePartsForChassis(String chassisType) {
        if (chassisType == null || chassisType.isBlank()) {
            return "Please specify a valid vehicle model code: PORSCHE_911, LAMBORGHINI_HURACAN, or KOENIGSEGG_AGERA.";
        }

        String normalizedChassis = chassisType.trim().toUpperCase();
        List<ModificationOption> compatibleParts = modificationOptionRepository.findAll().stream()
                .filter(option -> "ALL".equalsIgnoreCase(option.getCompatibleChassis())
                        || normalizedChassis.equalsIgnoreCase(option.getCompatibleChassis()))
                .toList();

        if (compatibleParts.isEmpty()) {
            return "No modification parts found for vehicle model '" + normalizedChassis
                    + "'. Supported vehicle model codes are PORSCHE_911, LAMBORGHINI_HURACAN, and KOENIGSEGG_AGERA.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Compatible modification parts for ").append(normalizedChassis).append(":\n");
        for (ModificationOption part : compatibleParts) {
            sb.append("- ID: ").append(part.getId())
              .append(" | Name: ").append(part.getName())
              .append(" | Category: ").append(part.getCategory())
              .append(" | Price: $").append(part.getPrice())
              .append(" | Chassis: ").append(part.getCompatibleChassis());
            if (part.getExclusiveGroup() != null && !part.getExclusiveGroup().isBlank()) {
                sb.append(" | Exclusive Group: ").append(part.getExclusiveGroup());
            }
            if (part.getDescription() != null && !part.getDescription().isBlank()) {
                sb.append(" | Description: ").append(part.getDescription());
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    @Tool(description = "Calculate a 10% booking deposit and 90% delivery balance quote for a base vehicle price and comma-separated modification IDs on a vehicle model code (PORSCHE_911, LAMBORGHINI_HURACAN, or KOENIGSEGG_AGERA).")
    public String calculateBuildQuote(String chassisType, double basePrice, String commaSeparatedModIds) {
        if (chassisType == null || chassisType.isBlank()) {
            return "Cannot calculate quote: chassisType is required (PORSCHE_911, LAMBORGHINI_HURACAN, or KOENIGSEGG_AGERA).";
        }
        if (basePrice < 0) {
            return "Cannot calculate quote: basePrice cannot be negative.";
        }

        String normalizedChassis = chassisType.trim().toUpperCase();
        List<Long> modificationIds = new ArrayList<>();

        if (commaSeparatedModIds != null && !commaSeparatedModIds.isBlank()
                && !"none".equalsIgnoreCase(commaSeparatedModIds.trim())) {
            String[] tokens = commaSeparatedModIds.split(",");
            for (String token : tokens) {
                String trimmed = token.trim();
                if (!trimmed.isEmpty()) {
                    try {
                        modificationIds.add(Long.parseLong(trimmed));
                    } catch (NumberFormatException ex) {
                        return "Invalid modification ID '" + trimmed + "'. Please provide comma-separated numeric IDs.";
                    }
                }
            }
        }

        try {
            BuildCalculationDto quote = showroomOrderService.previewBuild(
                    normalizedChassis,
                    BigDecimal.valueOf(basePrice),
                    modificationIds
            );

            String selectedNames = (quote.getSelectedOptions() == null || quote.getSelectedOptions().isEmpty())
                    ? "None"
                    : quote.getSelectedOptions().stream()
                            .map(opt -> opt.getName() + " (#" + opt.getId() + ", $" + opt.getPrice() + ")")
                            .collect(Collectors.joining(", "));

            return String.format(
                    "Build Quote for %s | Base Price: $%s | Modifications Total: $%s | Selected Parts: %s | Total Price: $%s | 10%% Booking Deposit: $%s | 90%% Delivery Balance Remaining: $%s",
                    normalizedChassis,
                    quote.getBasePrice(),
                    quote.getModificationsTotal(),
                    selectedNames,
                    quote.getTotalPrice(),
                    quote.getBookingDeposit(),
                    quote.getDeliveryDues()
            );
        } catch (IllegalArgumentException ex) {
            return "Quote calculation failed due to compatibility or selection rule: " + ex.getMessage();
        }
    }
}*/