package com.safety.womensafetybackend.controller;

import com.safety.womensafetybackend.entity.SensorData;
import com.safety.womensafetybackend.service.SensorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/arduino")
@CrossOrigin
public class SensorController {

    private final SensorService service;

    public SensorController(SensorService service) {
        this.service = service;
    }


    @PostMapping("/send")
    public SensorData receiveFromArduino(@RequestBody SensorData data) {
        return service.saveFromArduino(data);
    }

    @GetMapping("/all")
    public List<SensorData> getAllData() {
        return service.getAllData();
    }

    @GetMapping("/latest")
    public SensorData getLatestData() {
        return service.getLatestData();
    }
    @PostMapping("/reset")
    public SensorData resetEmergency() {
        return service.resetToSafe();
    }

}
