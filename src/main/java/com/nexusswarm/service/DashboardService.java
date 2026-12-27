package com.nexusswarm.service;

import com.nexusswarm.dto.DashboardSummary;
import com.nexusswarm.entity.SkuStatus;
import com.nexusswarm.entity.TaskStatus;
import com.nexusswarm.entity.UserStatus;
import com.nexusswarm.repository.OrderRepository;
import com.nexusswarm.repository.SkuRepository;
import com.nexusswarm.repository.TaskRepository;
import com.nexusswarm.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final SkuRepository skuRepository;
    private final OrderRepository orderRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public DashboardService(SkuRepository skuRepository, OrderRepository orderRepository,
                            TaskRepository taskRepository, UserRepository userRepository) {
        this.skuRepository = skuRepository;
        this.orderRepository = orderRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public DashboardSummary getSummary() {
        long totalSkus = skuRepository.count();
        long openOrders = orderRepository.countByStageLessThan(4);
        long lowStock = skuRepository.countByStatusNot(SkuStatus.OK);
        long critStock = skuRepository.countByStatus(SkuStatus.CRIT);
        long staffCount = userRepository.countByStatus(UserStatus.ACTIVE);
        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.countByStatus(TaskStatus.DONE);

        return new DashboardSummary(
                totalSkus,
                openOrders,
                lowStock,
                staffCount > 0 ? staffCount : 5,
                critStock,
                totalTasks,
                completedTasks
        );
    }

    public Map<String, Object> getThroughputChart() {
        List<String> days = Arrays.asList("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun");
        List<Integer> units = Arrays.asList(62, 74, 58, 81, 69, 90, 77);

        Map<String, Object> chart = new HashMap<>();
        chart.put("days", days);
        chart.put("units", units);
        chart.put("avgUnitsPerDay", 73);
        return chart;
    }
}
