package com.ambulance.route_optimizer.service;

import com.ambulance.route_optimizer.model.Hospital;
import com.ambulance.route_optimizer.repository.HospitalRepository;
import com.ambulance.route_optimizer.util.DistanceCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HospitalService {

    private final HospitalRepository hospitalRepository;

    private final DistanceCalculator distanceCalculator;


    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    public Hospital saveHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    public Hospital findNearestHospital(double lat, double lon) {

        List<Hospital> hospitals = hospitalRepository.findAll();

        Hospital nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Hospital h : hospitals) {
            double distance = distanceCalculator.calculate(
                    lat, lon,
                    h.getLatitude(), h.getLongitude()
            );

            if (distance < minDistance) {
                minDistance = distance;
                nearest = h;
            }
        }

        return nearest;
    }
}
