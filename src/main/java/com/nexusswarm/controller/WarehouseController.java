package com.nexusswarm.controller;

import com.nexusswarm.entity.WarehouseRack;
import com.nexusswarm.service.WarehouseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouse")
@CrossOrigin(origins = "*")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping("/floor")
    public ResponseEntity<List<WarehouseRack>> getFloorRacks() {
        return ResponseEntity.ok(warehouseService.getAllRacks());
    }

    @GetMapping("/racks/{code}")
    public ResponseEntity<Map<String, Object>> getRackDetails(@PathVariable String code) {
        return ResponseEntity.ok(warehouseService.getRackDetails(code));
    }
}
