package com.autosphere.showroom.entity;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "modification_options")
public class ModificationOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category; // PAINT, WHEELS, EXTERIOR, PERFORMANCE, INTERIOR

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "compatible_chassis", nullable = false)
    private String compatibleChassis; // ALL, GT_COUPE, SUV, SEDAN

    @Column(name = "exclusive_group")
    private String exclusiveGroup; // e.g., PAINT, WHEELS, SPOILER (null if stackable)

    @Column(name = "layer_image_url")
    private String layerImageUrl;

    @Column(length = 500)
    private String description;

    public ModificationOption() {
    }

    public ModificationOption(String name, String category, BigDecimal price,
                              String compatibleChassis, String exclusiveGroup,
                              String layerImageUrl, String description) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.compatibleChassis = compatibleChassis;
        this.exclusiveGroup = exclusiveGroup;
        this.layerImageUrl = layerImageUrl;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getCompatibleChassis() { return compatibleChassis; }
    public void setCompatibleChassis(String compatibleChassis) { this.compatibleChassis = compatibleChassis; }

    public String getExclusiveGroup() { return exclusiveGroup; }
    public void setExclusiveGroup(String exclusiveGroup) { this.exclusiveGroup = exclusiveGroup; }

    public String getLayerImageUrl() { return layerImageUrl; }
    public void setLayerImageUrl(String layerImageUrl) { this.layerImageUrl = layerImageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ModificationOption that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}