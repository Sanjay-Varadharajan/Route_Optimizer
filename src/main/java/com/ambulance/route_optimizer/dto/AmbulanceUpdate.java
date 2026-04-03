package com.ambulance.route_optimizer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AmbulanceUpdate {

    private double lat;
    private double lon;
    private double eta;          // minutes remaining
    private String status;       // EN_ROUTE, ARRIVED
    private String hospitalName;
}
