package com.ubermanager.controller;

import com.ubermanager.dto.RideDTO;
import com.ubermanager.model.Ride;
import com.ubermanager.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) { this.rideService = rideService; }

    @GetMapping
    public List<Ride> getAllRides() { return rideService.getAllRides(); }

    @GetMapping("/{id}")
    public ResponseEntity<Ride> getRide(@PathVariable Long id) {
        Ride r = rideService.getRideById(id);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }

    @PostMapping
    public ResponseEntity<Ride> createRide(@RequestBody RideDTO dto) {
        Ride ride = new Ride(dto.getDriverName(), dto.getPassengerName(), dto.getPickupLocation(),
                             dto.getDropLocation(), dto.getFare(), "BOOKED");
        Ride saved = rideService.createRide(ride);
        return ResponseEntity.created(URI.create("/api/rides/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Ride> updateStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            Ride updated = rideService.updateStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRide(@PathVariable Long id) {
        rideService.deleteRide(id);
        return ResponseEntity.noContent().build();
    }
}
