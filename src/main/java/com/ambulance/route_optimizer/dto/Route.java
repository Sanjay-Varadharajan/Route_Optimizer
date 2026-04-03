package com.ambulance.route_optimizer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Route {

    private String routeName;

    private double distance; //km

    private int congestionLevel; //1 to 10

    private double eta; //minute

    private double score;

}
