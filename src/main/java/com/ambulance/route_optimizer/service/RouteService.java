package com.ambulance.route_optimizer.service;

import com.ambulance.route_optimizer.Specialization.Specialization;
import com.ambulance.route_optimizer.dto.Route;
import com.ambulance.route_optimizer.model.Hospital;
import com.ambulance.route_optimizer.repository.HospitalRepository;
import com.ambulance.route_optimizer.util.DistanceCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RouteService {

    private final HospitalRepository hospitalRepository;

    private final RealRouteService realRouteService;

    public NearestHospitalRoute getNearestHospital(double patientLat, double patientLon,
                                                   Specialization emergencyType) {


        // 1. Filter by specialization (always include GENERAL as fallback)
        List<Specialization> acceptedTypes = emergencyType == Specialization.GENERAL
                ? List.of(Specialization.GENERAL)
                : List.of(emergencyType, Specialization.GENERAL);

        List<Hospital> hospitals = hospitalRepository.findBySpecializationIn(acceptedTypes);

        if (hospitals.isEmpty()) {
            hospitals = hospitalRepository.findAll();
        }

        // 2. Pre-filter: top 3 by straight-line Haversine distance
        List<Hospital> candidates = hospitals.stream()
                .sorted(Comparator.comparingDouble(h ->
                        DistanceCalculator.calculate(patientLat, patientLon,
                                h.getLatitude(), h.getLongitude())))
                .limit(3)
                .collect(Collectors.toList());

        // 3. Fire all ORS API calls in PARALLEL
        List<CompletableFuture<NearestHospitalRoute>> futures = candidates.stream()
                .map(h -> CompletableFuture.supplyAsync(() -> {
                    try {
                        Route route = realRouteService.getRoute(
                                patientLat, patientLon,
                                h.getLatitude(), h.getLongitude());
                        return new NearestHospitalRoute(h, route);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return null;
                    }
                }))
                .collect(Collectors.toList());

        // 4. Pick the one with the lowest ETA
        return futures.stream()
                .map(CompletableFuture::join)
                .filter(Objects::nonNull)
                .min(Comparator.comparingDouble(r -> r.getRoute().getEta()))
                .orElse(null);
    }

    // DTO
    public static class NearestHospitalRoute {
        private final Hospital hospital;
        private final Route route;

        public NearestHospitalRoute(Hospital hospital, Route route) {
            this.hospital = hospital;
            this.route = route;
        }

        public Hospital getHospital() { return hospital; }
        public Route getRoute() { return route; }
    }
}