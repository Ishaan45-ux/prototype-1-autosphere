package com.autosphere.showroom.config;

import com.autosphere.showroom.entity.ModificationOption;
import com.autosphere.showroom.repository.ModificationOptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ShowroomDataSeeder implements CommandLineRunner {

    private final ModificationOptionRepository modificationOptionRepository;

    public ShowroomDataSeeder(ModificationOptionRepository modificationOptionRepository) {
        this.modificationOptionRepository = modificationOptionRepository;
    }

    @Override
    public void run(String... args) {
        List<ModificationOption> existing = modificationOptionRepository.findAll();
        boolean hasVehicleSpecificCatalog = existing.stream()
                .anyMatch(opt -> "PORSCHE_911".equalsIgnoreCase(opt.getCompatibleChassis())
                        || "LAMBORGHINI_HURACAN".equalsIgnoreCase(opt.getCompatibleChassis())
                        || "KOENIGSEGG_AGERA".equalsIgnoreCase(opt.getCompatibleChassis()));

        if (hasVehicleSpecificCatalog) {
            return;
        }

        for (ModificationOption legacy : existing) {
            try {
                modificationOptionRepository.deleteById(legacy.getId());
            } catch (Exception ignored) {
                // Keep historical options referenced by existing orders
            }
        }

        List<ModificationOption> options = new ArrayList<>();
        options.addAll(porscheOptions());
        options.addAll(lamborghiniOptions());
        options.addAll(koenigseggOptions());
        modificationOptionRepository.saveAll(options);
    }

    private List<ModificationOption> porscheOptions() {
        return List.of(
                new ModificationOption("Weissach GT Silver Metallic", "PAINT", new BigDecimal("3500.00"),
                        "PORSCHE_911", "PAINT", "/uploads/porsche model 1.jpg",
                        "Factory studio metallic silver coat with clear ceramic satin protection."),
                new ModificationOption("Racing Yellow Atelier Trim", "PAINT", new BigDecimal("4200.00"),
                        "PORSCHE_911", "PAINT", "/uploads/porsche model 2.jpe",
                        "Iconic Motorsport Racing Yellow exterior livery with black GT3 RS side decals."),
                new ModificationOption("Obsidian Stealth City Spec", "PAINT", new BigDecimal("4800.00"),
                        "PORSCHE_911", "PAINT", "/uploads/black-porsche-911-in-the-city-d2izvvw8xef5n5gi.jpg",
                        "Deep obsidian metallic finish with darkened aero vents and stealth badge pack."),
                new ModificationOption("992 GT3 RS Pyro Red Centerlock Wheels", "WHEELS", new BigDecimal("6800.00"),
                        "PORSCHE_911", "WHEELS",
                        "/uploads/porsche-accessories/43832-gt3-rs-rad-original-porsche-992-gt3-rs-felgen-20-21-zoll-felgen-9gt601025af-9gt601025ah-pyrored-neu_4655df5.jpg",
                        "Genuine 20/21-inch forged 992 GT3 RS centerlock alloy wheels finished in Pyro Red."),
                new ModificationOption("Porsche Forged Satin Gold Magnesium Rims", "WHEELS", new BigDecimal("8500.00"),
                        "PORSCHE_911", "WHEELS", "/uploads/porsche-accessories/porsche-golden-rim.jpg",
                        "Ultra-lightweight forged magnesium wheels in Satin Aurum Gold reducing unsprung mass."),
                new ModificationOption("Porsche Classic Silver Multi-Spoke Wheels", "WHEELS", new BigDecimal("4900.00"),
                        "PORSCHE_911", "WHEELS",
                        "/uploads/porsche-accessories/original-porsche-felgen-sommer-und-winterkomplettraeder.webp",
                        "Precision-machined silver multi-spoke Porsche alloy wheels with full crest center caps."),
                new ModificationOption("Carbon-Fiber Swan-Neck DRS Rear Wing", "EXTERIOR", new BigDecimal("7400.00"),
                        "PORSCHE_911", "SPOILER", "/uploads/porsche-accessories/porsche spoiler.jpg",
                        "Motorsport-derived carbon-weave swan-neck rear wing with hydraulic DRS flap."),
                new ModificationOption("Weissach Track Aero Carbon Spoiler", "EXTERIOR", new BigDecimal("8900.00"),
                        "PORSCHE_911", "SPOILER", "/uploads/porsche-accessories/porsche spoiler 2.jpe",
                        "Extended high-downforce carbon rear spoiler calibrated for Nurburgring lap stability."),
                new ModificationOption("Titanium Center-Exit Track Exhaust", "PERFORMANCE", new BigDecimal("6200.00"),
                        "PORSCHE_911", null, "/uploads/porsche.jpg",
                        "Lightweight valved titanium exhaust liberating flat-six 9,000 RPM acoustics."),
                new ModificationOption("PCCB Carbon-Ceramic Brake Package", "PERFORMANCE", new BigDecimal("9210.00"),
                        "PORSCHE_911", null, "/uploads/porsche model 1.jpg",
                        "410mm cross-drilled carbon-ceramic rotors with Motorsport yellow 6-piston calipers."),
                new ModificationOption("Clubsport Carbon Bucket Seats & Roll Cage", "INTERIOR", new BigDecimal("5600.00"),
                        "PORSCHE_911", null, "/uploads/porsche model 2.jpe",
                        "Full CFRP bucket shells with bolted steel rear roll cage and 6-point harness mounts."),
                new ModificationOption("Race-Tex Alcantara & Carbon Trim Package", "INTERIOR", new BigDecimal("3400.00"),
                        "PORSCHE_911", null, "/uploads/porsche model 1.jpg",
                        "Hand-finished Race-Tex Alcantara cockpit with matte carbon fiber dashboard inlays.")
        );
    }
    private List<ModificationOption> lamborghiniOptions() {
        return List.of(
                new ModificationOption("Giallo Inti Pearl Metallic", "PAINT", new BigDecimal("4800.00"),
                        "LAMBORGHINI_HURACAN", "PAINT", "/uploads/lambhorgini_huracan.jpg",
                        "Signature triple-layer pearl yellow finish engineered for sculpted V10 bodywork."),
                new ModificationOption("Nero Noctis Stealth Matte Black", "PAINT", new BigDecimal("5900.00"),
                        "LAMBORGHINI_HURACAN", "PAINT", "/uploads/lambhorgini_huracan.jpg",
                        "Ad Personam satin black finish with gloss carbon aero contrast."),
                new ModificationOption("Verde Mantis Ad Personam", "PAINT", new BigDecimal("6400.00"),
                        "LAMBORGHINI_HURACAN", "PAINT", "/uploads/lambhorgini_huracan.jpg",
                        "High-intensity metallic emerald finish celebrating Sant'Agata track heritage."),
                new ModificationOption("20-Inch Aesir Forged Titanium Wheels", "WHEELS", new BigDecimal("5400.00"),
                        "LAMBORGHINI_HURACAN", "WHEELS", "/uploads/lambhorgini_huracan.jpg",
                        "Diamond-cut forged Aesir Y-spoke wheels wrapped in Pirelli P Zero Corsa rubber."),
                new ModificationOption("20-Inch Narvi Forged Bronze Centerlocks", "WHEELS", new BigDecimal("6700.00"),
                        "LAMBORGHINI_HURACAN", "WHEELS", "/uploads/lambhorgini_huracan.jpg",
                        "Lightweight forged satin bronze centerlock rims paired with anodized hub caps."),
                new ModificationOption("EVO Forged Carbon High-Downforce Wing", "EXTERIOR", new BigDecimal("7800.00"),
                        "LAMBORGHINI_HURACAN", "SPOILER", "/uploads/lambhorgini_huracan.jpg",
                        "Autoclave-cured forged composite rear wing delivering ALA-inspired cornering grip."),
                new ModificationOption("Performante Fixed Carbon Aero Wing", "EXTERIOR", new BigDecimal("8600.00"),
                        "LAMBORGHINI_HURACAN", "SPOILER", "/uploads/lambhorgini_huracan.jpg",
                        "Twin-pylon fixed carbon rear wing with integrated rear engine bay air ducts."),
                new ModificationOption("Akrapovic Titanium V10 Race Exhaust", "PERFORMANCE", new BigDecimal("8400.00"),
                        "LAMBORGHINI_HURACAN", null, "/uploads/lambhorgini_huracan.jpg",
                        "High-flow titanium sport exhaust cutting 11 kg while sharpening V10 throttle response."),
                new ModificationOption("Magneto-Rheological Track Suspension", "PERFORMANCE", new BigDecimal("4600.00"),
                        "LAMBORGHINI_HURACAN", null, "/uploads/lambhorgini_huracan.jpg",
                        "LDVI-linked adaptive dampers reacting within milliseconds to lateral G-loads."),
                new ModificationOption("EVO Sportivo Alcantara & Carbon Shell Seats", "INTERIOR", new BigDecimal("5200.00"),
                        "LAMBORGHINI_HURACAN", null, "/uploads/lambhorgini_huracan.jpg",
                        "Hexagonal-stitched Alcantara cockpit with Forged Composite console trim.")
        );
    }
    private List<ModificationOption> koenigseggOptions() {
        return List.of(
                new ModificationOption("Arctic White & Exposed Carbon Weave", "PAINT", new BigDecimal("18000.00"),
                        "KOENIGSEGG_AGERA", "PAINT", "/uploads/koenigsegg-agera.jpg",
                        "Hand-laid clear-coated carbon spine paired with pearl Arctic White panels and Aero Blue pinstripes."),
                new ModificationOption("Imperial Blue KNC Clear-Carbon Finish", "PAINT", new BigDecimal("24500.00"),
                        "KOENIGSEGG_AGERA", "PAINT", "/uploads/koenigsegg-agera.jpg",
                        "Koenigsegg Naked Carbon (KNC) tinted in deep Imperial Blue with diamond-polished weave."),
                new ModificationOption("Stealth Bare Carbon Aerospace Finish", "PAINT", new BigDecimal("32000.00"),
                        "KOENIGSEGG_AGERA", "PAINT", "/uploads/koenigsegg-agera.jpg",
                        "Unpainted raw satin carbon monocoque body saving 20 kg of lacquer weight."),
                new ModificationOption("Aircore Hollow Carbon Tri-Spoke Wheels", "WHEELS", new BigDecimal("28000.00"),
                        "KOENIGSEGG_AGERA", "WHEELS", "/uploads/koenigsegg-agera.jpg",
                        "Single-piece hollow carbon-fiber Aircore wheels weighing just 5.9 kg per corner."),
                new ModificationOption("Centerlock Forged Magnesium Aero Wheels", "WHEELS", new BigDecimal("19500.00"),
                        "KOENIGSEGG_AGERA", "WHEELS", "/uploads/koenigsegg-agera.jpg",
                        "High-speed certified forged magnesium wheels rated beyond 275 MPH."),
                new ModificationOption("Active Triplex Top-Mounted Carbon Wing", "EXTERIOR", new BigDecimal("22000.00"),
                        "KOENIGSEGG_AGERA", "SPOILER", "/uploads/koenigsegg-agera.jpg",
                        "Hydraulic top-mounted active carbon wing generating 450 kg of peak downforce."),
                new ModificationOption("One:1 Spec Dual-Plane Active Aero Wing", "EXTERIOR", new BigDecimal("29500.00"),
                        "KOENIGSEGG_AGERA", "SPOILER", "/uploads/koenigsegg-agera.jpg",
                        "Le Mans-inspired dual-element carbon rear wing with active airbrake actuation."),
                new ModificationOption("1MW Twin-Turbo Upgrade Package (1,341 HP)", "PERFORMANCE", new BigDecimal("45000.00"),
                        "KOENIGSEGG_AGERA", null, "/uploads/koenigsegg-agera.jpg",
                        "One-megawatt E85 flex-fuel calibration and titanium turbo housings for 1,341 HP output."),
                new ModificationOption("Inconel 3D-Printed Megawatt Exhaust", "PERFORMANCE", new BigDecimal("16500.00"),
                        "KOENIGSEGG_AGERA", null, "/uploads/koenigsegg-agera.jpg",
                        "Thin-wall 3D-printed Inconel rear muffler with signature center-exit titanium tips."),
                new ModificationOption("Anodized Aero Blue & Carbon Cockpit", "INTERIOR", new BigDecimal("14000.00"),
                        "KOENIGSEGG_AGERA", null, "/uploads/koenigsegg-agera.jpg",
                        "Bespoke billet-machined switchgear, carbon memory-foam seats, and blue contrast Alcantara.")
        );
    }
}
