package com.ambulance.route_optimizer.controller;

import com.ambulance.route_optimizer.model.Hospital;
import com.ambulance.route_optimizer.service.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital")
@CrossOrigin
@RequiredArgsConstructor
public class HospitalController {

    private final HospitalService hospitalService;


    @GetMapping("/view")
    public List<Hospital> getAllHospitals() {
        return hospitalService.getAllHospitals();
    }


    @PostMapping("/add")
    public Hospital addHospital(@RequestBody Hospital hospital) {
        return hospitalService.saveHospital(hospital);
    }


}
