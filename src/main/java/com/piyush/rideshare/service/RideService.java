package com.piyush.rideshare.service;

import com.piyush.rideshare.dto.RideRequest;
import com.piyush.rideshare.exception.BadRequestException;
import com.piyush.rideshare.exception.NotFoundException;
import com.piyush.rideshare.model.Ride;
import com.piyush.rideshare.model.User;
import com.piyush.rideshare.repository.RideRepository;
import com.piyush.rideshare.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    public RideService(RideRepository rideRepository, UserRepository userRepository) {
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
    }

    // Helper: Get the currently logged-in user from the Security Context
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new NotFoundException("Current user not found in database");
        }
        return user;
    }

    // 1. Passenger requests a ride
    public Ride createRide(RideRequest request) {
        User passenger = getCurrentUser();

        Ride ride = new Ride();
        ride.setUserId(passenger.getId());
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setStatus("REQUESTED");

        return rideRepository.save(ride);
    }

    // 2. Passenger views their own ride history
    public List<Ride> getMyRides() {
        User user = getCurrentUser();
        return rideRepository.findByUserId(user.getId());
    }

    // 3. Driver views all available (REQUESTED) rides
    public List<Ride> getAvailableRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    // 4. Driver accepts a ride
    public Ride acceptRide(String rideId) {
        User driver = getCurrentUser();

        // Find ride or throw error
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found with id: " + rideId));

        // Check if already taken
        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride is not available");
        }

        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");
        return rideRepository.save(ride);
    }

    // 5. Complete a ride (Driver or Passenger can trigger this)
    public Ride completeRide(String rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"ACCEPTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride cannot be completed unless it is ACCEPTED");
        }

        ride.setStatus("COMPLETED");
        return rideRepository.save(ride);
    }
}