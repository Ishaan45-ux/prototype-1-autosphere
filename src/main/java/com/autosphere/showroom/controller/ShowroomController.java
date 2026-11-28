package com.autosphere.showroom.controller;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.autosphere.showroom.dto.BuildCalculationDto;
import com.autosphere.showroom.dto.OrderRequestDto;
import com.autosphere.showroom.entity.ModificationOption;
import com.autosphere.showroom.entity.VehicleOrder;
import com.autosphere.showroom.repository.ModificationOptionRepository;
import com.autosphere.showroom.repository.VehicleOrderRepository;
import com.autosphere.showroom.service.ShowroomOrderService;

@Controller
public class ShowroomController {

    private final ModificationOptionRepository modificationOptionRepository;
    private final ShowroomOrderService showroomOrderService;
    private final VehicleOrderRepository vehicleOrderRepository;

    public ShowroomController(ModificationOptionRepository modificationOptionRepository,
                              ShowroomOrderService showroomOrderService,
                              VehicleOrderRepository vehicleOrderRepository) {
        this.modificationOptionRepository = modificationOptionRepository;
        this.showroomOrderService = showroomOrderService;
        this.vehicleOrderRepository = vehicleOrderRepository;
    }

    @GetMapping("/")
    public String showroomHome() {
        return "index";
    }

    @GetMapping("/configure")
    public String configureBaseVehicle() {
        return "userhome";
    }

    private String resolveVehicleImageUrl(String chassis) {
        if (chassis == null) {
            return "/uploads/porsche%20model%201.jpg";
        }
        return switch (chassis.trim().toUpperCase()) {
            case "PORSCHE_911" -> "/uploads/porsche%20model%201.jpg";
            case "LAMBORGHINI_HURACAN" -> "/uploads/lambhorgini_huracan.jpg";
            case "KOENIGSEGG_AGERA" -> "/uploads/koenigsegg-agera.jpg";
            default -> "/uploads/porsche%20model%201.jpg";
        };
    }
    @GetMapping("/accessories")
    public String selectAccessories(@RequestParam String model,
                                    @RequestParam String chassis,
                                    @RequestParam BigDecimal basePrice,
                                    Model uiModel) {
        List<String> categoryOrder = List.of("PAINT", "WHEELS", "EXTERIOR", "PERFORMANCE", "INTERIOR");
        List<ModificationOption> compatibleOptions = modificationOptionRepository.findAll().stream()
                .filter(opt -> "ALL".equalsIgnoreCase(opt.getCompatibleChassis())
                        || chassis.equalsIgnoreCase(opt.getCompatibleChassis()))
                .toList();

        Map<String, List<ModificationOption>> grouped = compatibleOptions.stream()
                .collect(Collectors.groupingBy(
                        ModificationOption::getCategory,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));

        Map<String, List<ModificationOption>> optionsByCategory = new LinkedHashMap<>();
        for (String cat : categoryOrder) {
            List<ModificationOption> list = grouped.get(cat);
            if (list != null && !list.isEmpty()) {
                optionsByCategory.put(cat, list);
            }
        }
        grouped.forEach((cat, list) -> {
            if (list != null && !list.isEmpty()) {
                optionsByCategory.putIfAbsent(cat, list);
            }
        });
        uiModel.addAttribute("selectedModel", model);
        uiModel.addAttribute("chassisType", chassis);
        uiModel.addAttribute("basePrice", basePrice);
        uiModel.addAttribute("baseImageUrl", resolveVehicleImageUrl(chassis));
        uiModel.addAttribute("optionsByCategory", optionsByCategory);
        uiModel.addAttribute("totalOptionCount", compatibleOptions.size());
        return "productlist_user";
    }

    @GetMapping("/build-cart")
    public String buildCart() {
        return "cart";
    }

    @PostMapping("/api/preview")
    @ResponseBody
    public ResponseEntity<?> previewBuild(@RequestBody PreviewBuildRequest request) {
        try {
            BuildCalculationDto calc = showroomOrderService.previewBuild(
                    request.getChassisType(),
                    request.getBasePrice(),
                    request.getModificationIds()
            );
            return ResponseEntity.ok(calc);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/orders")
    public String placeOrder(@ModelAttribute OrderRequestDto request,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        try {
            if (request.getCustomerName() == null || request.getCustomerName().isBlank()) {
                throw new IllegalArgumentException("Customer name is required to confirm your build.");
            }
            if (request.getCustomerEmail() == null || request.getCustomerEmail().isBlank()) {
                throw new IllegalArgumentException("Customer email is required to confirm your build.");
            }
            if (request.getBaseModelName() == null || request.getBaseModelName().isBlank()
                    || request.getChassisType() == null || request.getChassisType().isBlank()
                    || request.getBasePrice() == null) {
                throw new IllegalArgumentException("Please select a base vehicle before placing an order.");
            }
            VehicleOrder savedOrder = showroomOrderService.placeOrder(request);
            model.addAttribute("order", savedOrder);
            return "order_confirmation";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/build-cart";
        }
    }

    public static class PreviewBuildRequest {
        private String chassisType;
        private BigDecimal basePrice;
        private List<Long> modificationIds;

        public String getChassisType() { return chassisType; }
        public void setChassisType(String chassisType) { this.chassisType = chassisType; }
        public BigDecimal getBasePrice() { return basePrice; }
        public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }
        public List<Long> getModificationIds() { return modificationIds; }
        public void setModificationIds(List<Long> modificationIds) { this.modificationIds = modificationIds; }
    }
}
