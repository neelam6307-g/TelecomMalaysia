package com.practice.Telecom.Malaysia.repository;

import com.practice.Telecom.Malaysia.entity.TelecomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelecomRepository extends JpaRepository<TelecomEntity, Long> {
    // Optional custom query
    // List<TelecomEntity> findByCustomerId(String customerId);
}
