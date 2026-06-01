package com.momentec.m3pim.repository;

import com.momentec.m3pim.entity.BatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchRepository extends JpaRepository<BatchEntity, String> {
}
