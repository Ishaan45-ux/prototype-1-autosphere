package com.autosphere.showroom.repository;

import com.autosphere.showroom.entity.VehicleOrder;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleOrderRepository extends JpaRepository<VehicleOrder, Long> {

    Optional<VehicleOrder> findByOrderNumberIgnoreCase(String orderNumber);
}

