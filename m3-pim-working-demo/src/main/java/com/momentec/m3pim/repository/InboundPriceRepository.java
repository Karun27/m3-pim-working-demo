package com.momentec.m3pim.repository;

import com.momentec.m3pim.entity.InboundPriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface InboundPriceRepository extends JpaRepository<InboundPriceEntity, Long> {
    List<InboundPriceEntity> findByBatchIdAndRecordStatus(String batchId, String recordStatus);
    long countByBatchId(String batchId);
    Optional<InboundPriceEntity> findTopByPriceItemNumberOrderByIdDesc(String priceItemNumber);
}
