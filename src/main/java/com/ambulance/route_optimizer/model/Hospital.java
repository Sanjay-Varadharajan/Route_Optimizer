package com.ambulance.route_optimizer.model;

import com.ambulance.route_optimizer.Specialization.Specialization;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer hospitalId;

    private String hospitalName;

    private double latitude;

    private double longitude;

    @Enumerated(EnumType.STRING)
    private Specialization specialization = Specialization.GENERAL;
}
