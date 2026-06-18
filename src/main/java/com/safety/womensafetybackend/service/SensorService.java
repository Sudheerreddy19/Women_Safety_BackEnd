package com.safety.womensafetybackend.service;

import com.safety.womensafetybackend.entity.SensorData;
import com.safety.womensafetybackend.repository.SensorDataRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SensorService {

    private final SensorDataRepository repository;

    public SensorService(SensorDataRepository repository) {
        this.repository = repository;
    }


    public SensorData saveFromArduino(SensorData data) {

        data.setTimestamp(LocalDateTime.now());


        if ("EMERGENCY".equalsIgnoreCase(data.getStatus())) {
            data.setStatus("EMERGENCY");
        }

        else if (data.getPulseRate() > 100 || data.getTemperature() > 38) {
            data.setStatus("EMERGENCY");
        }

        else {
            data.setStatus("SAFE");
        }

        return repository.save(data);
    }


    public SensorData resetToSafe() {

        SensorData data = new SensorData();
        data.setStatus("SAFE");
        data.setTimestamp(LocalDateTime.now());

        return repository.save(data);
    }


    public List<SensorData> getAllData() {
        return repository.findAll();
    }

    public SensorData getLatestData() {
        return repository.findAll()
                .stream()
                .reduce((first, second) -> second)
                .orElse(null);
    }
}
