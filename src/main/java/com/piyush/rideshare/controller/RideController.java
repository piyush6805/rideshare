package com.piyush.rideshare.controller;

import com.piyush.rideshare.dto.RideRequest;
import com.piyush.rideshare.model.Ride;
import com.piyush.rideshare.service.RideService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // --- USER ENDPOINTS ---
    @PostMapping("/rides")
    public Ride requestRide(@Valid @RequestBody RideRequest request) {
        return rideService.createRide(request);
    }

    @GetMapping("/user/rides")
    public List<Ride> getMyRides() {
        return rideService.getMyRides();
    }

    // --- DRIVER ENDPOINTS ---
    @GetMapping("/driver/rides/requests")
    public List<Ride> getAvailableRides() {
        return rideService.getAvailableRides();
    }

    @PostMapping("/driver/rides/{rideId}/accept")
    public Ride acceptRide(@PathVariable String rideId) {
        return rideService.acceptRide(rideId);
    }

    // --- SHARED ENDPOINTS ---
    @PostMapping("/rides/{rideId}/complete")
    public Ride completeRide(@PathVariable String rideId) {
        return rideService.completeRide(rideId);
    }
}