package com.system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ChallanRepository extends JpaRepository<Challan, Long> {
    List<Challan> findByVehicleNumberIgnoreCase(String vehicleNumber);
}