package com.inventory.search_service_backend.repository;

import com.inventory.search_service_backend.entity.ReceivingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReceivingRecordRepository extends JpaRepository<ReceivingRecord, Long> {
}
