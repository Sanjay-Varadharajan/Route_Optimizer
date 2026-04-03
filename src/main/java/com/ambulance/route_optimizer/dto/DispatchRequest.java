package com.ambulance.route_optimizer.dto;

import com.ambulance.route_optimizer.Specialization.Specialization;
import lombok.Data;

@Data
public class DispatchRequest {
    private double patientLat;
    private double patientLon;
    private Specialization emergencyType = Specialization.GENERAL;
}
