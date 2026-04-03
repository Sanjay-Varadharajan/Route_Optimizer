package com.ambulance.route_optimizer.service;

import com.ambulance.route_optimizer.dto.AmbulanceUpdate;
import com.ambulance.route_optimizer.model.Hospital;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingService {

    private final SimpMessagingTemplate messagingTemplate;

    private static final int STEPS = 20;          // 20 updates × 2s = 40s demo
    private static final int INTERVAL_MS = 2000;

    @Async
    public void startTracking(double startLat, double startLon,
                              Hospital hospital, double totalEtaMinutes) {
        double endLat = hospital.getLatitude();
        double endLon = hospital.getLongitude();

        for (int i = 0; i <= STEPS; i++) {
            double progress = (double) i / STEPS;

            // Linear interpolation along the route
            double currentLat = startLat + (endLat - startLat) * progress;
            double currentLon = startLon + (endLon - startLon) * progress;
            double etaRemaining = totalEtaMinutes * (1 - progress);

            String status = (i == STEPS) ? "ARRIVED" : "EN_ROUTE";

            AmbulanceUpdate update = new AmbulanceUpdate(
                    currentLat, currentLon,
                    Math.round(etaRemaining * 10.0) / 10.0,
                    status,
                    hospital.getHospitalName()
            );

            messagingTemplate.convertAndSend("/topic/ambulance", update);

            if (i == STEPS) break;

            try {
                Thread.sleep(INTERVAL_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

}
