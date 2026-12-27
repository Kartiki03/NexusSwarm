package com.nexusswarm.service;

import com.nexusswarm.dto.SkuRequest;
import com.nexusswarm.entity.Sku;
import com.nexusswarm.entity.SkuStatus;
import com.nexusswarm.repository.SkuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InventoryService {

    private final SkuRepository skuRepository;
    private final ActivityService activityService;

    public InventoryService(SkuRepository skuRepository, ActivityService activityService) {
        this.skuRepository = skuRepository;
        this.activityService = activityService;
    }

    public List<Sku> getAllSkus(String filter, String search) {
        if (filter != null && !filter.isEmpty() && !"all".equalsIgnoreCase(filter)) {
            try {
                SkuStatus status = SkuStatus.valueOf(filter.toUpperCase());
                return skuRepository.filterSkus(status, search);
            } catch (IllegalArgumentException e) {
                // Ignore invalid status enum
            }
        }
        if (search != null && !search.trim().isEmpty()) {
            return skuRepository.searchSkus(search.trim());
        }
        return skuRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<Sku> getSkuById(Long id) {
        return skuRepository.findById(id);
    }

    public Optional<Sku> getSkuByCode(String code) {
        return skuRepository.findBySkuCode(code);
    }

    public Sku createSku(SkuRequest request) {
        if (skuRepository.findBySkuCode(request.getSkuCode()).isPresent()) {
            throw new IllegalArgumentException("SKU code already exists: " + request.getSkuCode());
        }
        Sku sku = new Sku(
                request.getSkuCode().trim(),
                request.getName().trim(),
                request.getCategory().trim(),
                request.getZone().trim().toUpperCase(),
                request.getRack().trim().toUpperCase(),
                request.getQuantity(),
                request.getReorderThreshold(),
                request.getUnitPrice()
        );
        Sku saved = skuRepository.save(sku);
        activityService.log("<b>New SKU</b> added: <b>" + saved.getSkuCode() + "</b> (" + saved.getName() + ") in Zone " + saved.getZone(), "var(--amber)");
        return saved;
    }

    public Sku updateSku(Long id, SkuRequest request) {
        Sku existing = skuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("SKU not found with ID: " + id));

        int oldQty = existing.getQuantity();
        existing.setName(request.getName().trim());
        existing.setCategory(request.getCategory().trim());
        existing.setZone(request.getZone().trim().toUpperCase());
        existing.setRack(request.getRack().trim().toUpperCase());
        existing.setQuantity(request.getQuantity());
        existing.setReorderThreshold(request.getReorderThreshold());
        if (request.getUnitPrice() != null) {
            existing.setUnitPrice(request.getUnitPrice());
        }
        Sku saved = skuRepository.save(existing);

        if (oldQty != saved.getQuantity()) {
            int diff = saved.getQuantity() - oldQty;
            String diffStr = (diff > 0 ? "+" : "") + diff;
            activityService.log("Stock updated for <b>" + saved.getSkuCode() + "</b> (" + diffStr + " units, now " + saved.getQuantity() + ")", "var(--cyan)");
        }
        return saved;
    }

    public void deleteSku(Long id) {
        Sku sku = skuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("SKU not found with ID: " + id));
        skuRepository.delete(sku);
        activityService.log("SKU deleted: <b>" + sku.getSkuCode() + "</b> (" + sku.getName() + ")", "var(--red)");
    }

    public List<Sku> getLowStockAlerts() {
        return skuRepository.findByStatusNot(SkuStatus.OK);
    }

    public long getTotalCount() {
        return skuRepository.count();
    }

    public long getLowStockCount() {
        return skuRepository.countByStatusNot(SkuStatus.OK);
    }
}
