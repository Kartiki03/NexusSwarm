package com.nexusswarm.controller;

import com.nexusswarm.dto.SkuRequest;
import com.nexusswarm.entity.Sku;
import com.nexusswarm.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public ResponseEntity<List<Sku>> getInventory(
            @RequestParam(required = false) String filter,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(inventoryService.getAllSkus(filter, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sku> getSkuById(@PathVariable Long id) {
        return inventoryService.getSkuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Sku> getSkuByCode(@PathVariable String code) {
        return inventoryService.getSkuByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/alerts")
    public ResponseEntity<List<Sku>> getLowStockAlerts() {
        return ResponseEntity.ok(inventoryService.getLowStockAlerts());
    }

    @PostMapping
    public ResponseEntity<Sku> createSku(@Valid @RequestBody SkuRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.createSku(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sku> updateSku(@PathVariable Long id, @Valid @RequestBody SkuRequest request) {
        return ResponseEntity.ok(inventoryService.updateSku(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSku(@PathVariable Long id) {
        inventoryService.deleteSku(id);
        return ResponseEntity.noContent().build();
    }
}
