package com.piyush.rideshare.repository;

import com.piyush.rideshare.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface RideRepository extends MongoRepository<Ride, String> {

    // Find rides where status is "REQUESTED" (for drivers)
    List<Ride> findByStatus(String status);

    // Find history of a specific passenger
    List<Ride> findByUserId(String userId);
}