package com.safety.womensafetybackend.repository;

import com.safety.womensafetybackend.entity.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorDataRepository
        extends JpaRepository<SensorData, Long> {
}
