package com.nexusswarm.repository;

import com.nexusswarm.entity.WarehouseRack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseRackRepository extends JpaRepository<WarehouseRack, Long> {

    Optional<WarehouseRack> findByCode(String code);

    List<WarehouseRack> findAllByOrderByCodeAsc();

    List<WarehouseRack> findByZoneOrderByRackNumberAsc(String zone);
}
