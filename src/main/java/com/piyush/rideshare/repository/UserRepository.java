package com.piyush.rideshare.repository;

import com.piyush.rideshare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    // Returns null if username is not found
    User findByUsername(String username);
}