package com.nexusswarm.service;

import com.nexusswarm.entity.Sku;
import com.nexusswarm.entity.WarehouseRack;
import com.nexusswarm.repository.SkuRepository;
import com.nexusswarm.repository.WarehouseRackRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class WarehouseService {

    private final WarehouseRackRepository rackRepository;
    private final SkuRepository skuRepository;

    public WarehouseService(WarehouseRackRepository rackRepository, SkuRepository skuRepository) {
        this.rackRepository = rackRepository;
        this.skuRepository = skuRepository;
    }

    public List<WarehouseRack> getAllRacks() {
        List<WarehouseRack> racks = rackRepository.findAllByOrderByCodeAsc();
        if (racks.isEmpty()) {
            initFloorRacks();
            racks = rackRepository.findAllByOrderByCodeAsc();
        }
        return racks;
    }

    public Optional<WarehouseRack> getRackByCode(String code) {
        return rackRepository.findByCode(code.toUpperCase());
    }

    public Map<String, Object> getRackDetails(String code) {
        String rackCode = code.toUpperCase();
        WarehouseRack rack = rackRepository.findByCode(rackCode)
                .orElse(new WarehouseRack(rackCode, rackCode.substring(0, 1), Integer.parseInt(rackCode.substring(1)), "empty", 0, 1000, "Today"));

        // Find SKUs assigned to this zone/rack
        List<Sku> allSkus = skuRepository.findAll();
        List<Sku> matchingSkus = allSkus.stream()
                .filter(s -> s.getZone().equalsIgnoreCase(rack.getZone()))
                .toList();

        Map<String, Object> response = new HashMap<>();
        response.put("code", rack.getCode());
        response.put("zone", rack.getZone());
        response.put("status", rack.getStatus());
        response.put("unitsStored", rack.getUnitsStored());
        response.put("capacity", rack.getCapacity());
        response.put("lastCounted", rack.getLastCounted());
        response.put("skus", matchingSkus);

        return response;
    }

    public void initFloorRacks() {
        if (rackRepository.count() > 0) return;

        String[] zones = {"A", "B", "C", "D", "E"};
        List<WarehouseRack> racks = new ArrayList<>();

        for (int r = 0; r < 5; r++) {
            for (int c = 1; c <= 8; c++) {
                String code = zones[r] + c;
                int roll = (r * 8 + c) % 9;
                String status = "ok";
                int qty = 350 + (r * 120 + c * 25);
                if (roll == 2) {
                    status = "low";
                    qty = 95;
                } else if (roll == 5) {
                    status = "crit";
                    qty = 28;
                } else if (roll == 8) {
                    status = "empty";
                    qty = 0;
                }
                racks.add(new WarehouseRack(code, zones[r], c, status, qty, 1000, "Today"));
            }
        }
        rackRepository.saveAll(racks);
    }
}
