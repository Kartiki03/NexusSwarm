package com.nexusswarm.config;

import com.nexusswarm.entity.*;
import com.nexusswarm.repository.*;
import com.nexusswarm.service.WarehouseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final UserRepository userRepository;
    private final SkuRepository skuRepository;
    private final OrderRepository orderRepository;
    private final TaskRepository taskRepository;
    private final ActivityLogRepository activityLogRepository;
    private final WarehouseService warehouseService;

    public DataSeeder(UserRepository userRepository,
                      SkuRepository skuRepository,
                      OrderRepository orderRepository,
                      TaskRepository taskRepository,
                      ActivityLogRepository activityLogRepository,
                      WarehouseService warehouseService) {
        this.userRepository = userRepository;
        this.skuRepository = skuRepository;
        this.orderRepository = orderRepository;
        this.taskRepository = taskRepository;
        this.activityLogRepository = activityLogRepository;
        this.warehouseService = warehouseService;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedInventory();
        seedOrders();
        seedTasks();
        seedActivityLogs();
        warehouseService.initFloorRacks();
        log.info(">>> NexusSwarm database seed initialization completed successfully.");
    }

    private void seedUsers() {
        if (userRepository.count() == 0) {
            log.info("Seeding initial users...");
            List<User> users = Arrays.asList(
                    new User("Alex Devon", "alex.devon@nexusswarm.io", Role.ADMIN, UserStatus.ACTIVE),
                    new User("Priya Nair", "priya.nair@nexusswarm.io", Role.MANAGER, UserStatus.ACTIVE),
                    new User("Jordan Cole", "jordan.cole@nexusswarm.io", Role.STAFF, UserStatus.ACTIVE),
                    new User("Sam Ruiz", "sam.ruiz@nexusswarm.io", Role.STAFF, UserStatus.ACTIVE),
                    new User("Dana Wolfe", "dana.wolfe@nexusswarm.io", Role.MANAGER, UserStatus.INVITED)
            );
            userRepository.saveAll(users);
        }
    }

    private void seedInventory() {
        if (skuRepository.count() == 0) {
            log.info("Seeding initial SKUs...");
            List<Sku> skus = Arrays.asList(
                    new Sku("NX-1042", "M8 Hex Bolt (100pk)", "Fasteners", "A2", "R14", 1280, 400, new BigDecimal("450.00")),
                    new Sku("NX-2210", "USB-C Cable 1m", "Electronics", "B5", "R03", 96, 150, new BigDecimal("299.00")),
                    new Sku("NX-3387", "Corrugated Box (M)", "Packaging", "C1", "R22", 4200, 800, new BigDecimal("35.00")),
                    new Sku("NX-4456", "Cotton Tee — Navy L", "Apparel", "D4", "R09", 18, 60, new BigDecimal("699.00")),
                    new Sku("NX-5521", "Bubble Wrap Roll", "Packaging", "C2", "R11", 340, 150, new BigDecimal("520.00")),
                    new Sku("NX-6034", "Wireless Mouse", "Electronics", "B4", "R07", 52, 100, new BigDecimal("750.00")),
                    new Sku("NX-7188", "Steel Shelf Bracket", "Hardware", "A5", "R18", 610, 200, new BigDecimal("180.00")),
                    new Sku("NX-8290", "Packing Tape 48mm", "Packaging", "C1", "R25", 29, 120, new BigDecimal("85.00")),
                    new Sku("NX-9013", "LED Strip 5m", "Electronics", "B2", "R01", 210, 80, new BigDecimal("450.00")),
                    new Sku("NX-9944", "Denim Jacket — M", "Apparel", "D2", "R05", 74, 70, new BigDecimal("1850.00"))
            );
            skuRepository.saveAll(skus);
        }
    }

    private void seedOrders() {
        if (orderRepository.count() == 0) {
            log.info("Seeding initial orders...");
            List<Order> orders = Arrays.asList(
                    new Order("ORD-8841", "Meridian Retail", 6, "₹18,400", 2, "Today, 4:30pm"),
                    new Order("ORD-8842", "Nova Traders", 2, "₹4,120", 4, "Dispatched"),
                    new Order("ORD-8843", "BluePeak Corp", 11, "₹52,900", 1, "Today, 6:00pm"),
                    new Order("ORD-8844", "Coastal Supplies", 3, "₹7,650", 3, "Today, 5:15pm"),
                    new Order("ORD-8845", "Fenwick & Co", 8, "₹31,200", 0, "Awaiting pick"),
                    new Order("ORD-8846", "Amber Logistics", 1, "₹1,890", 4, "Dispatched")
            );
            orderRepository.saveAll(orders);
        }
    }

    private void seedTasks() {
        if (taskRepository.count() == 0) {
            log.info("Seeding initial floor tasks...");
            List<Task> tasks = Arrays.asList(
                    new Task("Cycle count — Zone A racks 10-18", "A2", TaskPriority.HIGH, TaskStatus.TODO, "Jordan Cole"),
                    new Task("Pick ORD-8843 (11 items)", "D4", TaskPriority.HIGH, TaskStatus.TODO, "Jordan Cole"),
                    new Task("Restock bubble wrap — C zone", "C2", TaskPriority.MED, TaskStatus.DOING, "Sam Ruiz"),
                    new Task("Pack ORD-8844", "C1", TaskPriority.MED, TaskStatus.DOING, "Jordan Cole"),
                    new Task("Label new SKU intake — Electronics", "B4", TaskPriority.LOW, TaskStatus.DONE, "Sam Ruiz"),
                    new Task("Dispatch confirm — ORD-8846", "C1", TaskPriority.LOW, TaskStatus.DONE, "Priya Nair")
            );
            taskRepository.saveAll(tasks);
        }
    }

    private void seedActivityLogs() {
        if (activityLogRepository.count() == 0) {
            log.info("Seeding initial activity feed...");
            List<ActivityLog> logs = Arrays.asList(
                    new ActivityLog("<b>Jordan Cole</b> updated stock for NX-2210 (−12 units)", "var(--cyan)"),
                    new ActivityLog("Order <b>ORD-8843</b> moved to Picking", "var(--amber)"),
                    new ActivityLog("<b>Reorder alert</b> triggered for NX-8290 (Packing Tape)", "var(--red)"),
                    new ActivityLog("<b>Priya Nair</b> assigned 3 tasks to Zone C", "var(--cyan)"),
                    new ActivityLog("Order <b>ORD-8846</b> dispatched", "var(--green)"),
                    new ActivityLog("<b>Alex Devon</b> added user Sam Ruiz (Staff)", "var(--amber)")
            );
            activityLogRepository.saveAll(logs);
        }
    }
}
