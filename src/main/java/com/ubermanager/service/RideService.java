package com.ubermanager.service;

import com.ubermanager.model.Ride;
import com.ubermanager.repository.RideRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public List<Ride> getAllRides() { return rideRepository.findAll(); }

    public Ride getRideById(Long id) { return rideRepository.findById(id).orElse(null); }

    @Transactional
    public Ride createRide(Ride ride) {
        if (ride.getStatus() == null) ride.setStatus("BOOKED");
        return rideRepository.save(ride);
    }

    @Transactional
    public Ride updateStatus(Long id, String status) {
        Ride r = rideRepository.findById(id).orElseThrow(() -> new RuntimeException("Ride not found"));
        r.setStatus(status);
        return rideRepository.save(r);
    }

    @Transactional
    public void deleteRide(Long id) { rideRepository.deleteById(id); }
}
