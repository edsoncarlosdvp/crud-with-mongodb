package com.edcarlos.edcorps.infrastructure.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.edcarlos.edcorps.infrastructure.entities.User;

public interface UserRepository extends MongoRepository<User, String> {
  
}
