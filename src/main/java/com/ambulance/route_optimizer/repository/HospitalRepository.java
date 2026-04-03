package com.ambulance.route_optimizer.repository;

import com.ambulance.route_optimizer.Specialization.Specialization;
import com.ambulance.route_optimizer.model.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HospitalRepository extends JpaRepository<Hospital,Integer> {
    List<Hospital> findBySpecializationIn(List<Specialization> specializations);
}
