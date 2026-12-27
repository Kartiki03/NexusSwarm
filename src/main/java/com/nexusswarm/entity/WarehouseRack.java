package com.nexusswarm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "warehouse_racks")
public class WarehouseRack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code; // e.g. A1, A2 ... E8

    @Column(nullable = false)
    private String zone; // A, B, C, D, E

    @Column(name = "rack_number", nullable = false)
    private Integer rackNumber;

    @Column(nullable = false)
    private String status = "ok"; // ok, low, crit, empty

    @Column(name = "units_stored", nullable = false)
    private Integer unitsStored = 0;

    @Column(nullable = false)
    private Integer capacity = 1000;

    @Column(name = "last_counted")
    private String lastCounted = "Today";

    public WarehouseRack() {}

    public WarehouseRack(String code, String zone, Integer rackNumber, String status, Integer unitsStored, Integer capacity, String lastCounted) {
        this.code = code;
        this.zone = zone;
        this.rackNumber = rackNumber;
        this.status = status != null ? status : "ok";
        this.unitsStored = unitsStored != null ? unitsStored : 0;
        this.capacity = capacity != null ? capacity : 1000;
        this.lastCounted = lastCounted != null ? lastCounted : "Today";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public Integer getRackNumber() { return rackNumber; }
    public void setRackNumber(Integer rackNumber) { this.rackNumber = rackNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getUnitsStored() { return unitsStored; }
    public void setUnitsStored(Integer unitsStored) { this.unitsStored = unitsStored; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getLastCounted() { return lastCounted; }
    public void setLastCounted(String lastCounted) { this.lastCounted = lastCounted; }
}
