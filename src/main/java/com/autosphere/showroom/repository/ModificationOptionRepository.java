package com.autosphere.showroom.repository;

import com.autosphere.showroom.entity.ModificationOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModificationOptionRepository extends JpaRepository<ModificationOption, Long> {
}

