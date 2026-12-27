package com.nexusswarm.repository;

import com.nexusswarm.entity.Sku;
import com.nexusswarm.entity.SkuStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SkuRepository extends JpaRepository<Sku, Long> {

    Optional<Sku> findBySkuCode(String skuCode);

    List<Sku> findByStatus(SkuStatus status);

    List<Sku> findByStatusNot(SkuStatus status);

    long countByStatus(SkuStatus status);

    long countByStatusNot(SkuStatus status);

    List<Sku> findAllByOrderByCreatedAtDesc();

    @Query("SELECT s FROM Sku s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(s.skuCode) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(s.category) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Sku> searchSkus(@Param("query") String query);

    @Query("SELECT s FROM Sku s WHERE (:status IS NULL OR s.status = :status) AND (:query IS NULL OR :query = '' OR LOWER(s.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(s.skuCode) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Sku> filterSkus(@Param("status") SkuStatus status, @Param("query") String query);
}
