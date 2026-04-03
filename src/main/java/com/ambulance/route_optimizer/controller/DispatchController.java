package com.ambulance.route_optimizer.controller;

import com.ambulance.route_optimizer.dto.DispatchRequest;
import com.ambulance.route_optimizer.model.Hospital;
import com.ambulance.route_optimizer.service.RouteService;
import com.ambulance.route_optimizer.service.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dispatch")
public class DispatchController {

    private final RouteService routeService;

    private final TrackingService trackingService;

    public DispatchController(RouteService routeService, TrackingService trackingService) {
        this.routeService = routeService;
        this.trackingService = trackingService;
    }

    @PostMapping("/nearest-hospital")
    public ResponseEntity<?> dispatch(@RequestBody DispatchRequest request) {

        RouteService.NearestHospitalRoute nearest = routeService.getNearestHospital(
                request.getPatientLat(),
                request.getPatientLon(),
                request.getEmergencyType()
        );

        if (nearest == null) {
            return ResponseEntity.status(404).body("No hospital found");
        }

        // Kick off live WebSocket tracking asynchronously
        trackingService.startTracking(
                request.getPatientLat(),
                request.getPatientLon(),
                nearest.getHospital(),
                nearest.getRoute().getEta()
        );

        return ResponseEntity.ok(nearest);
    }


    @GetMapping("/nearest-hospital")
    public ResponseEntity<?> dispatchGet(@RequestBody DispatchRequest request) {

        RouteService.NearestHospitalRoute nearest = routeService.getNearestHospital(
                request.getPatientLat(),
                request.getPatientLon(),
                request.getEmergencyType()
        );

        if (nearest == null) {
            return ResponseEntity.status(404).body("No hospital found");
        }

        // Kick off live WebSocket tracking asynchronously
        trackingService.startTracking(
                request.getPatientLat(),
                request.getPatientLon(),
                nearest.getHospital(),
                nearest.getRoute().getEta()
        );

        return ResponseEntity.ok(nearest);
    }
}
