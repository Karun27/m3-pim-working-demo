package com.momentec.m3pim.repository;

import com.momentec.m3pim.entity.InboundProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface InboundProductRepository extends JpaRepository<InboundProductEntity, Long> {
    List<InboundProductEntity> findByBatchIdAndRecordStatus(String batchId, String recordStatus);
    long countByBatchId(String batchId);
    Optional<InboundProductEntity> findTopByProductSkuOrderByIdDesc(String productSku);
}
