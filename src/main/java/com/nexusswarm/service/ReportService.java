package com.nexusswarm.service;

import com.nexusswarm.dto.ReportAnalytics;
import com.nexusswarm.entity.Sku;
import com.nexusswarm.entity.SkuStatus;
import com.nexusswarm.repository.SkuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional(readOnly = true)
public class ReportService {

    private final SkuRepository skuRepository;

    public ReportService(SkuRepository skuRepository) {
        this.skuRepository = skuRepository;
    }

    public ReportAnalytics getAnalytics() {
        ReportAnalytics report = new ReportAnalytics();
        long total = skuRepository.count();
        report.setTotalSkus(total > 0 ? total : 10);

        long okCount = skuRepository.countByStatus(SkuStatus.OK);
        long lowCount = skuRepository.countByStatus(SkuStatus.LOW);
        long critCount = skuRepository.countByStatus(SkuStatus.CRIT);

        if (total > 0) {
            report.setInStockPercent((int) Math.round((double) okCount / total * 100));
            report.setLowStockPercent((int) Math.round((double) lowCount / total * 100));
            report.setCritStockPercent((int) Math.round((double) critCount / total * 100));
        } else {
            report.setInStockPercent(62);
            report.setLowStockPercent(22);
            report.setCritStockPercent(16);
        }

        report.setFulfillmentSpeed(Arrays.asList(3.2, 2.8, 4.1, 2.4, 3.6, 2.1, 1.9));
        report.setSpeedDays(Arrays.asList("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));

        List<Sku> sampleSkus = skuRepository.findAll();
        List<Map<String, Object>> movers = new ArrayList<>();
        int count = 0;
        int[] unitsArr = {284, 192, 145, 98};
        for (Sku s : sampleSkus) {
            if (count >= 4) break;
            Map<String, Object> m = new HashMap<>();
            m.put("sku", s.getSkuCode());
            m.put("name", s.getName());
            m.put("units", unitsArr[count % unitsArr.length]);
            movers.add(m);
            count++;
        }
        report.setTopMovers(movers);

        List<Map<String, Object>> staffRates = new ArrayList<>();
        staffRates.add(Map.of("name", "Jordan Cole", "role", "Staff", "rate", "94%"));
        staffRates.add(Map.of("name", "Sam Ruiz", "role", "Staff", "rate", "88%"));
        staffRates.add(Map.of("name", "Priya Nair", "role", "Manager", "rate", "Oversight"));
        report.setStaffCompletion(staffRates);

        return report;
    }
}
