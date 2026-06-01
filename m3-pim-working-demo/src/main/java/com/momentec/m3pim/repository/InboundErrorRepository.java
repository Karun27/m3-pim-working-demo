package com.momentec.m3pim.repository;

import com.momentec.m3pim.entity.InboundErrorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InboundErrorRepository extends JpaRepository<InboundErrorEntity, Long> {
    List<InboundErrorEntity> findByBatchIdOrderByCreatedAtDesc(String batchId);
}
