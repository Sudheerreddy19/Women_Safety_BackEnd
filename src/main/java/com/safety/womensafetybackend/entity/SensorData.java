package com.safety.womensafetybackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "sensor_data")
@Data
public class SensorData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int pulseRate;
    private double temperature;

    private double latitude;
    private double longitude;
    private int battery;


    private String status;
    private LocalDateTime timestamp;
}
