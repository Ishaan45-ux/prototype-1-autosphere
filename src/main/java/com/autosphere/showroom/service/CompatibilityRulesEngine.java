package com.autosphere.showroom.service;

import com.autosphere.showroom.entity.ModificationOption;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class CompatibilityRulesEngine {

    public static final Set<String> SUPPORTED_CHASSIS = Set.of(
            "PORSCHE_911",
            "LAMBORGHINI_HURACAN",
            "KOENIGSEGG_AGERA"
    );

    public void validateSelection(String chassisType, List<ModificationOption> options) {
        if (chassisType == null || chassisType.isBlank()) {
            throw new IllegalArgumentException("Vehicle model code is required for compatibility validation.");
        }

        String normalizedChassis = chassisType.trim().toUpperCase();
        if (!SUPPORTED_CHASSIS.contains(normalizedChassis)) {
            throw new IllegalArgumentException(
                    "Unsupported vehicle model '" + chassisType
                    + "'. Supported showroom models are PORSCHE_911, LAMBORGHINI_HURACAN, and KOENIGSEGG_AGERA."
            );
        }

        if (options == null || options.isEmpty()) {
            return;
        }

        Set<String> seenExclusiveGroups = new HashSet<>();

        for (ModificationOption option : options) {
            if (option == null) {
                continue;
            }

            String compatibleChassis = option.getCompatibleChassis();
            boolean isUniversal = "ALL".equalsIgnoreCase(compatibleChassis);
            boolean matchesChassis = compatibleChassis != null
                    && compatibleChassis.trim().equalsIgnoreCase(normalizedChassis);

            if (!isUniversal && !matchesChassis) {
                throw new IllegalArgumentException(
                        "Modification '" + option.getName() + "' (compatible with " + compatibleChassis
                        + ") is incompatible with vehicle model '" + normalizedChassis + "'."
                );
            }

            String exclusiveGroup = option.getExclusiveGroup();
            if (exclusiveGroup != null && !exclusiveGroup.isBlank()) {
                String normalizedGroup = exclusiveGroup.trim().toUpperCase();
                if (!seenExclusiveGroups.add(normalizedGroup)) {
                    throw new IllegalArgumentException(
                            "Multiple modifications cannot be selected for exclusive group: " + exclusiveGroup
                    );
                }
            }
        }
    }
}
